package org.example.ch11_exercises.config;

import org.example.ch11_exercises.controllers.PaymentsController;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
@EnableFeignClients(basePackages = "org.example.ch11_exercises.proxies")
public class ProjectConfig {

    @Bean
    public WebClient webClient() {
        return WebClient
                .builder()
                .build();
    }

    //@Bean
    //public RestTemplate restTemplate() {
    //    return new RestTemplate();
    //}
}

