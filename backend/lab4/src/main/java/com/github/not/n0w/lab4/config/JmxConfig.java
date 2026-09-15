package com.github.not.n0w.lab4.config;

import com.github.not.n0w.lab4.monitoring.mbeans.HitsCounter;
import com.github.not.n0w.lab4.monitoring.mbeans.HitsPercentage;
import com.github.not.n0w.lab4.monitoring.mbeans.ThreadsCounter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.management.*;
import javax.management.monitor.CounterMonitor;
import javax.management.monitor.GaugeMonitor;
import java.lang.management.ManagementFactory;

@Configuration
public class JmxConfig {
    @Bean
    public MBeanServer mBeanServer(HitsCounter hitsCounter, HitsPercentage hitsPercentage, ThreadsCounter threadsCounter) throws MalformedObjectNameException, NotCompliantMBeanException, InstanceAlreadyExistsException, MBeanRegistrationException {
        MBeanServer server = ManagementFactory.getPlatformMBeanServer();
        server.registerMBean(hitsCounter, new ObjectName("myapp:type=HitsCounter"));
        server.registerMBean(hitsPercentage, new ObjectName("myapp:type=HitsPercentage"));
        server.registerMBean(threadsCounter, new ObjectName("myapp:type=ThreadsCounter"));

        CounterMonitor counterMonitor = new CounterMonitor();
        server.registerMBean(counterMonitor, new ObjectName("myapp:type=MissesInRowMonitor"));

        counterMonitor.addObservedObject(new ObjectName("myapp:type=HitsCounter"));
        counterMonitor.setObservedAttribute("MissesInRow");
        counterMonitor.setGranularityPeriod(200);
        counterMonitor.setInitThreshold(3);
        counterMonitor.setNotify(true);
        counterMonitor.start();

        return server;
    }
}

// попадбание обр 2 java потоками каждый из потоков ставит ид попадания. Все действия логгируются, появление потоков их действия.
// Создать mbean на количество потоков, которые взаимодействуют с сущностью