package com.fideljose.SpringMiscellaneousExamples;

import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope(BeanDefinition.SCOPE_PROTOTYPE)
public class CustomeRunnable implements Runnable{

    @Override
    public void run(){
        try {
            System.out.println("Va a ejecutar la tarea!");
            Thread.sleep(3000);
            System.out.println("Ha ejecutado la tarea!");
            System.out.println( "Nombre Hilo" + Thread.currentThread().getName());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
