package com.fideljose.SpringMiscellaneousExamples;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class springMiscellaneousExamplesApplication {

	public static void main(String[] args) {
		ApplicationContext ac = SpringApplication.run(springMiscellaneousExamplesApplication.class, args);
		for(String beanName : ac.getBeanDefinitionNames()){
			System.out.println("Bean -> " + beanName);
		}
		System.out.println("Hilo -> " + Thread.currentThread().getName());
	}

}
