package com.fideljose.SpringMiscellaneousExamples.threads;

import com.fideljose.SpringMiscellaneousExamples.service.AsyncService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/api/v1")
public class AsyncController {

    private final AsyncService asyncService;

    public AsyncController(AsyncService asyncService) {
        this.asyncService = asyncService;
    }

    @GetMapping("/slow-method")
    public String asyncTask() throws ExecutionException, InterruptedException {
        //return asyncService.slowMethodService().get();
        asyncService.slowMethodService();
        return "LISTO";
    }

}
