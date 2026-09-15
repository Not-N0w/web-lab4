package com.github.not.n0w.lab4.monitoring;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@RequiredArgsConstructor
@Getter
@Setter
public class AreaStats {
    private final String name;
    private int totalHits;
    private int misses;

    public void hit(boolean isHit) {
        if(!isHit) misses++;
        totalHits++;
    }

    public void clearStats() {
        totalHits = 0;
        misses = 0;
    }
}
