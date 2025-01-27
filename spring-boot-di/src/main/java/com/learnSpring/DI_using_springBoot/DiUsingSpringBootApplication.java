package com.learnSpring.DI_using_springBoot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DiUsingSpringBootApplication {

	public static void main(String[] args) {

		// this will return our ioc container (which later be used to get beans)
		ApplicationContext context = SpringApplication.run(DiUsingSpringBootApplication.class, args);

		Dev normalObjHunBhaiOfDev = context.getBean(Dev.class);			// ah so this one also won't take argument as string

		normalObjHunBhaiOfDev.build();
		normalObjHunBhaiOfDev.comp1.compile();

	}

}
