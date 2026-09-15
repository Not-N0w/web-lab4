package com.github.not.n0w.lab4.monitoring.mbeans;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class HitsPercentage implements HitsPercentageMBean {
    private final HitsCounter hitsCounter;

    @Override
    public float getMissesPercentage() {
        if (hitsCounter.getTotalHits() == 0) return 0;
        else return hitsCounter.getMisses() / (float) hitsCounter.getTotalHits() * 100;
    }
}
