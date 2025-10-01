package com.fideljose.SpringMiscellaneousExamples.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@EnableAsync
public class AsyncService {

    @Async
    public CompletableFuture<Void> slowMethodService(){
        try {
            Thread.sleep(3000);
//            return CompletableFuture.supplyAsync(() -> {
//                return "LISTO!!!";
//            });
            return CompletableFuture.runAsync(()-> {
                System.out.println("TERMINO DE HACER SU TRABAJO!!!");
            });
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
