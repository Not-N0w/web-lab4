package com.github.not.n0w.lab4.service;

import com.github.not.n0w.lab4.dto.HitRequestDto;
import com.github.not.n0w.lab4.dto.HitResponseDto;
import com.github.not.n0w.lab4.model.Hit;
import com.github.not.n0w.lab4.model.HitThreadInfo;
import com.github.not.n0w.lab4.monitoring.events.HitEvent;
import com.github.not.n0w.lab4.monitoring.events.MissEvent;
import com.github.not.n0w.lab4.monitoring.mbeans.HitsCounter;
import com.github.not.n0w.lab4.monitoring.mbeans.ThreadsCounter;
import com.github.not.n0w.lab4.repository.HitRepository;
import jdk.jfr.Event;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class HitService {
    private final HitRepository hitRepository;
    private final AreaCheckService areaCheckService;
    private final SecurityService securityService;
    private final HitsCounter hitsCounter;
    private final ThreadsCounter threadsCounter;


    @Value("${service.user.id}")
    private String serviceUserId;

    @Transactional
    public void hit(HitRequestDto dto) {
        long timestamp = System.nanoTime();
        int quadrant = areaCheckService.getQuadrant(dto.getX(), dto.getY());
        boolean isHit = areaCheckService.checkArea(dto.getX(), dto.getY(), dto.getR());

        String userId = securityService.currentUserId();
        if (userId == null) {
            userId = serviceUserId;
        }

        String x = dto.getX().toPlainString();
        String y = dto.getY().toPlainString();
        String r = dto.getR().toPlainString();

        Event event = isHit
                ? new HitEvent(x, y, r, quadrant)
                : new MissEvent(x, y, r, quadrant);

        event.begin();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        Hit hit = Hit.builder()
                .x(dto.getX())
                .y(dto.getY())
                .r(dto.getR())
                .currentTime(LocalDateTime.now().format(formatter))
                .hit(isHit)
                .userId(userId)
                .executionTime((System.nanoTime() - timestamp) / 1_000_000_000.0)
                .build();

        Thread th1 = new Thread(() -> {
            threadsCounter.setThreadStartTime(Thread.currentThread().getId(), LocalDateTime.now().toString());
            System.out.println("Thread 1 started id = " + Thread.currentThread().getId());
            hit.setThread1Id(Thread.currentThread().getId());
            System.out.println("Thread 1 ended id =" + Thread.currentThread().getId());
            threadsCounter.setThreadEndTime(Thread.currentThread().getId(), LocalDateTime.now().toString());
        });

        Thread th2 = new Thread(() -> {
            threadsCounter.setThreadStartTime(Thread.currentThread().getId(), LocalDateTime.now().toString());
            System.out.println("Thread 2 started id = " + Thread.currentThread().getId());
            hit.setThread2Id(Thread.currentThread().getId());
            System.out.println("Thread 2 ended id =" + Thread.currentThread().getId());
            threadsCounter.setThreadEndTime(Thread.currentThread().getId(), LocalDateTime.now().toString());
        });

        th1.start();
        th2.start();

        String hitCoords = "x=%s,y=%s,r=%s,quadrant=%s".formatted(x, y, r, quadrant);
        threadsCounter.addThread(th1, hitCoords);
        threadsCounter.addThread(th2, hitCoords);

        hitsCounter.hit(isHit,quadrant);
        hitRepository.save(hit);
        event.commit();
    }

    @Transactional(readOnly = true)
    public List<HitResponseDto> getAll() {
        return hitRepository.findByUserIdOrderByCurrentTimeAsc(securityService.currentUserId())
                .stream()
                .map(hit -> new HitResponseDto(
                        hit.getX(),
                        hit.getY(),
                        hit.getR(),
                        hit.getHit(),
                        hit.getCurrentTime(),
                        hit.getExecutionTime()
                ))
                .collect(Collectors.toList());
    }
    @Transactional(readOnly = true)
    public void clear() {
        hitRepository.deleteAllByUserId(securityService.currentUserId());
    }
}
