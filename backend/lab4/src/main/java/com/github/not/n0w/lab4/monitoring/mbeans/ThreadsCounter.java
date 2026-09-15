package com.github.not.n0w.lab4.monitoring.mbeans;

import com.github.not.n0w.lab4.model.HitThreadInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Component
@Slf4j
public class ThreadsCounter implements ThreadsCounterMXBean{
    List<HitThreadInfo> threads = new ArrayList<>();
    Map<Long, String> threadStartTimes = new ConcurrentHashMap<>();
    Map<Long, String> threadEndTimes = new ConcurrentHashMap<>();


    @Override
    public List<HitThreadInfo> getThreads() {
        return threads;
    }

    public void addThread(Thread thread, String hitCoords) {
        String startTime = threadStartTimes.get(thread.getId());
        String endTime = threadEndTimes.get(thread.getId());

        if(startTime == null) {
            log.info("Start time of thread {} is still not set", thread.getId());
        }
        if (endTime == null) {
            log.info("End time of thread {} is still not set", thread.getId());
        }

        HitThreadInfo info = new HitThreadInfo(
                hitCoords,
                thread.getId(),
                startTime == null ? "not set" : startTime,
                endTime == null ? "not set" : endTime
        );
        threads.add(info);
    }

    @Override
    public void updateTime() {
        for(HitThreadInfo info : threads) {
            String startTime = threadStartTimes.get(info.getThreadId());
            String endTime = threadEndTimes.get(info.getThreadId());
            info.setThreadEnd(endTime);
            info.setThreadStart(startTime);
        }
    }

    public void setThreadStartTime(long id, String startTime) {
        threadStartTimes.put(id, startTime);
    }
    public void setThreadEndTime(long id, String startTime) {
        threadEndTimes.put(id, startTime);
    }
}
