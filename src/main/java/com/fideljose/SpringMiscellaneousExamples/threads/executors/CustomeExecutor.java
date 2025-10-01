package com.fideljose.SpringMiscellaneousExamples.threads.executors;

import com.fideljose.SpringMiscellaneousExamples.CustomeRunnable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.concurrent.ExecutorService;

@Component
@Repository
@Service
public class CustomeExecutor {

    @Autowired
    private ExecutorService executorService;

    @Autowired
    private CustomeRunnable customeRunnable;

    @Autowired
    private CustomeRunnable customeRunnable2;

    @Autowired
    private CustomeRunnable customeRunnable3;

    @Autowired
    private CustomeRunnable customeRunnable4;

    @Autowired
    private CustomeRunnable customeRunnable5;


    public void exec() {
        executorService.submit(customeRunnable);
        executorService.submit(customeRunnable2);
        executorService.submit(customeRunnable3);
        executorService.submit(customeRunnable4);
        executorService.submit(customeRunnable5);
        executorService.shutdown();
    }
}
