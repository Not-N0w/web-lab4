# Software Engineering Fundamentals — Lab 4

ITMO University | JVM Monitoring, Profiling and Performance Analysis

[Full Laboratory Report](report.pdf)

## Assignment

Extend the [Web Programming Lab 4](https://github.com/Not-N0w/web-lab4) application with JVM monitoring capabilities, perform load testing, analyze application performance, and investigate memory leaks.

## JMX Monitoring

- Implement an MXBean to track the total number of submitted points, misses, and statistics for each coordinate quadrant.
- Implement an MBean to calculate the percentage of misses.
- Send JMX notifications after three consecutive misses.
- Configure a `CounterMonitor` and compare its behavior with custom notifications.
- Enable remote JMX monitoring with optional SSL encryption.
- Monitor JVM metrics using JConsole and VisualVM.

## Java Flight Recorder

Implement custom `HitEvent` and `MissEvent` events to record point coordinates, radius, quadrant, and processing duration.

Analyze recorded events using JDK Mission Control and investigate CPU usage, memory consumption, garbage collection, exceptions, and thread blocking.

## Load Testing and Profiling

Use Apache JMeter to simulate concurrent users and compare the performance overhead of different profiling techniques.

| Profiling Method | Throughput (req/s) | Average Response Time (ms) |
|---|---:|---:|
| No profiler | 278.16 | 4 |
| Java Flight Recorder | 273.90 | 6 |
| VisualVM Sampler | 267.44 | 7 |
| VisualVM Profiler | 112.70 | 230 |

The instrumentation profiler introduced significant overhead and caused the application to crash under high load. Its measurements were collected before the crash.

## Memory Leak Investigation

Develop a separate Spring application with an intentional memory leak and diagnose it using heap dumps.

- Reproduce an `OutOfMemoryError` under load.
- Analyze retained heap sizes, dominator trees, and paths to GC roots using Eclipse Memory Analyzer.
- Identify unintended references to enclosing objects held by cached inner class instances.
- Resolve the issue by converting the inner class into a static nested class.
- Verify the fix through repeated load testing and heap dump analysis.

The fix reduced the cache's retained heap size from approximately 410 MB to 36 KB.

## Technologies and Tools

- **Application:** Java, Spring Framework, WildFly, Docker.
- **Monitoring:** JMX, MBeans, MXBeans, JConsole.
- **Profiling:** Java Flight Recorder, JDK Mission Control, VisualVM.
- **Load Testing:** Apache JMeter.
- **Memory Analysis:** Eclipse Memory Analyzer (MAT).
