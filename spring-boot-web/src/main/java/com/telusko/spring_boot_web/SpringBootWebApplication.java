package com.telusko.spring_boot_web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootWebApplication {

	public static void main(String[] args) {

		SpringApplication.run(SpringBootWebApplication.class, args);
	}

	// we are getting the error because by default we are sending the request for home page 	||		localhost:8080/ -> that's home right
	// and there is nothing found/ to handle on the server side      because we haven't managed it yet

	//  #2  url is a request 	->		 ur url represents the request
}
