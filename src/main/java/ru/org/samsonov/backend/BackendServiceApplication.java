package ru.org.samsonov.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.mail.MailProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import ru.org.samsonov.backend.config.properties.BoomqProperties;

@SpringBootApplication(scanBasePackages = {"ru.pflb.boomq.backend"})
@EnableScheduling
@EnableAsync
@EnableFeignClients
@EnableConfigurationProperties({BoomqProperties.class, MailProperties.class})
public class BackendServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BackendServiceApplication.class, args);
    }
}
