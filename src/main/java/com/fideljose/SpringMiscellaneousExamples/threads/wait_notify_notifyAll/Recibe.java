package com.fideljose.SpringMiscellaneousExamples.threads.wait_notify_notifyAll;

import org.springframework.stereotype.Component;

@Component
public class Recibe implements Runnable{

    final Bandeja bandeja;

    public Recibe(Bandeja bandeja) {
        this.bandeja = bandeja;
    }

    @Override
    public void run() {
        synchronized (bandeja) {
            try {
                bandeja.wait();
                if (bandeja.contenido.isPresent()) {
                    System.out.printf("La bandeja tiene %d caracteres",
                            bandeja.contenido.get().length());
                } else {
                    System.out.println("Contenido no esta presente!!!");
                }
            } catch (InterruptedException e) {
                System.out.println("ERROR EN CLA CLASE 'Recibe'");
            }
        }

    }

}
