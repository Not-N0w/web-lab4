package com.github.not.n0w.lab4.monitoring.mbeans;

import com.github.not.n0w.lab4.model.HitThreadInfo;

import java.util.List;

// hit.Info threadId threadStart ThreadEnd
public interface ThreadsCounterMXBean {
    List<HitThreadInfo> getThreads();
    void updateTime();
}
