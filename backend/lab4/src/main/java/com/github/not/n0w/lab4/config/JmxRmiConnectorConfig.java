package com.github.not.n0w.lab4.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;
import org.springframework.jmx.support.ConnectorServerFactoryBean;
import org.springframework.remoting.rmi.RmiRegistryFactoryBean;

import javax.management.remote.rmi.RMIConnectorServer;
import javax.rmi.ssl.SslRMIClientSocketFactory;
import javax.rmi.ssl.SslRMIServerSocketFactory;
import java.util.HashMap;
import java.util.Map;

@Configuration
public class JmxRmiConnectorConfig {


    @Value("${jmx.rmi.host:127.0.0.1}")
    private String rmiHost;


    @Value("${jmx.rmi.port:9013}")
    private Integer rmiPort;


    @Value("${jmx.secure:false}")
    private boolean secure;


    @Bean
    public RmiRegistryFactoryBean rmiRegistry() {
        RmiRegistryFactoryBean bean = new RmiRegistryFactoryBean();
        bean.setPort(rmiPort);
        bean.setAlwaysCreate(true);
        return bean;
    }


    @Bean
    @DependsOn("rmiRegistry")
    public ConnectorServerFactoryBean connectorServerFactoryBean() throws Exception {
        ConnectorServerFactoryBean bean = new ConnectorServerFactoryBean();
        bean.setObjectName("connector:name=rmi");
        bean.setServiceUrl(String.format(
                "service:jmx:rmi://%s:9012/jndi/rmi://%s:%s/jmxrmi",
                rmiHost, rmiHost, rmiPort));

        if (secure) {
            Map<String, Object> env = new HashMap<>();
            env.put(RMIConnectorServer.RMI_CLIENT_SOCKET_FACTORY_ATTRIBUTE,
                    new SslRMIClientSocketFactory());
            env.put(RMIConnectorServer.RMI_SERVER_SOCKET_FACTORY_ATTRIBUTE,
                    new SslRMIServerSocketFactory());
            env.put("jmx.remote.x.password.file", "/jmx/jmxremote.password");
            env.put("jmx.remote.x.access.file", "/jmx/jmxremote.access");
            bean.setEnvironmentMap(env);
        }
        return bean;
    }
}





// service:jmx:rmi://127.0.0.1:9012/jndi/rmi://127.0.0.1:9013/jmxrmi
