package com.github.not.n0w.lab4.monitoring.mbeans;


import com.github.not.n0w.lab4.monitoring.AreaStats;

import java.util.List;

public interface HitsCounterMXBean {
    int getTotalHits();
    int getMisses();
    int getMissesInRow();
    List<AreaStats> getAreaHits();
    void hit(boolean isHit, int quadrant);
    void clearHits();
}
