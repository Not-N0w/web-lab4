package com.github.not.n0w.lab4.monitoring.mbeans;

import com.github.not.n0w.lab4.monitoring.AreaStats;
import com.github.not.n0w.lab4.monitoring.mbeans.HitsCounterMXBean;
import org.springframework.stereotype.Component;

import javax.management.Notification;
import javax.management.NotificationBroadcasterSupport;
import java.util.List;

@Component
public class HitsCounter extends NotificationBroadcasterSupport implements HitsCounterMXBean {
    private final List<AreaStats> areaHits;
    private int missesInRow;
    private int sequenceNumber;

    public HitsCounter() {
        areaHits = List.of(
                new AreaStats("Quadrant 1"),
                new AreaStats("Quadrant 2"),
                new AreaStats("Quadrant 3"),
                new AreaStats("Quadrant 4")
        );
    }

    @Override
    public int getMissesInRow() {
        return missesInRow;
    }

    @Override
    public int getTotalHits() {
        return areaHits.stream()
                .map(AreaStats::getTotalHits)
                .reduce(0, Integer::sum);
    }

    @Override
    public List<AreaStats> getAreaHits() {
        return areaHits;
    }


    @Override
    public int getMisses() {
        return areaHits.stream()
                .map(AreaStats::getMisses)
                .reduce(0, Integer::sum);
    }
    private long nextSeq() {
        return ++sequenceNumber;
    }

    @Override
    public void hit(boolean isHit, int quadrant) {
        areaHits.get(quadrant).hit(isHit);
        if(!isHit) {
            missesInRow++;
            if (missesInRow >= 3) {
                Notification n = new Notification(
                        "point.miss.streak",
                        this,
                        nextSeq(),
                        System.currentTimeMillis(),
                        "3 misses in a row"
                );
                sendNotification(n);
            }
        }
        else {
            missesInRow = 0;
        }
    }

    @Override
    public void clearHits() {
        for(AreaStats stats : areaHits) {
            stats.clearStats();
        }
        missesInRow = 0;
    }
}
