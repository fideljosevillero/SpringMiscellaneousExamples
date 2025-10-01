package com.fideljose.SpringMiscellaneousExamples.config;


import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Configuration
public class Config {

    @Bean
    public ExecutorService executorService(){
        return Executors.newFixedThreadPool(3);
    }

    // Auto-configurations
    @Bean
    @ConditionalOnProperty(name = "feature.algo", havingValue = "true" )
    public ConditionalOnPropertyTest conditionalOnPropertyTest(){
        return new ConditionalOnPropertyTest("Algo!!!");
    }
}
