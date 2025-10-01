
package com.fideljose.SpringMiscellaneousExamples.threads.wait_notify_notifyAll;

import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class Entrega implements Runnable{

    final Bandeja bandeja;

    public Entrega(Bandeja bandeja) {
        this.bandeja = bandeja;
    }

    @Override
    public void run() {
        synchronized (bandeja) {
            bandeja.contenido = Optional.of("Lorem ipsum dolor sit amet, consectetur adipiscing elit. " +
                    "Nullam vulputate, elit ut elementum congue, tortor nisl interdum sapien, " +
                    "in vehicula felis nisl sit amet augue. Fusce in elementum quam. " +
                    "Pellentesque auctor nisi quis metus pellentesque vulputate. Lorem ipsum " +
                    "dolor sit amet, consectetur adipiscing elit. Nulla suscipit nisi nibh, " +
                    "non commodo nunc interdum sed. Vivamus in sodales odio. Mauris lacinia " +
                    "facilisis nulla, quis laoreet dui iaculis a. Pellentesque habitant morbi " +
                    "tristique senectus et netus et malesuada fames ac turpis egestas. Class " +
                    "aptent taciti sociosqu ad litora torquent per conubia nostra, per " +
                    "inceptos himenaeos.");
            bandeja.notify();
        }
    }
}
