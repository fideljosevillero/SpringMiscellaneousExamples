package com.fideljose.SpringMiscellaneousExamples.threads.wait_notify_notifyAll;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Getter
@Setter
@Component
public class Bandeja {

    public Optional<String> contenido;

}
