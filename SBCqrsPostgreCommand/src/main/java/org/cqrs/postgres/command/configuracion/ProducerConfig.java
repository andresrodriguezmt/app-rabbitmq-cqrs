package org.cqrs.postgres.command.configuracion;

import co.rabbitmq.Producer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProducerConfig {

    private static final String host = "localhost";
    private static final int puerto = 5672;
    private static final String usuario = "guest";
    private static final String contrasenia = "guest";
    private static final String virtualHost = "apprabbit";
    @Bean
    public Producer producer() {
        return new Producer(host, puerto, usuario, contrasenia, virtualHost);
    }
}
