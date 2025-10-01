package com.fideljose.SpringMiscellaneousExamples;

import com.fideljose.SpringMiscellaneousExamples.threads.executors.CustomeExecutor;
import com.fideljose.SpringMiscellaneousExamples.threads.wait_notify_notifyAll.Entrega;
import com.fideljose.SpringMiscellaneousExamples.threads.wait_notify_notifyAll.Recibe;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api")
@RestController
public class CallExecutorController {

    @Autowired
    private CustomeExecutor customeExecutor;

    @Autowired
    private Recibe recibe;
    @Autowired
    private Entrega entrega;

    @RequestMapping("/executors")
    public String executors(){
        customeExecutor.exec();
        return "Respuesta!!!";
    }

    @RequestMapping("/notify")
    public String notifyAndNotifyAll() throws InterruptedException {
        Thread recibidor = new Thread(recibe);
        Thread entregador = new Thread(entrega);
        recibidor.start();
        entregador.start();
        return "listo";
    }
}
