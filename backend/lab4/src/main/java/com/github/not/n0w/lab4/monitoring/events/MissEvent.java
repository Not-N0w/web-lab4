package com.github.not.n0w.lab4.monitoring.events;

import jdk.jfr.Category;
import jdk.jfr.Event;
import jdk.jfr.Label;
import jdk.jfr.Threshold;
import lombok.AllArgsConstructor;

@Label("Miss Event")
@Threshold("2 ms")
@Category("lab4")
@AllArgsConstructor
public class MissEvent extends Event {
    String x;
    String y;
    String r;
    int quadrant;
}
