package com.example.securitydemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class SecuritydemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SecuritydemoApplication.class, args);
	}

}



//Okay, so you can see we have also taken care of making sure that the dtos are separate, like the request
// and response objects are separate. We have three classes that are helping us do uh like one is the filter,
// ike the custom filter which is auth token filter. We have a helper class which is jwt utils. We have this
// class which is used to handle the unauthorized requests. Right. So auth entrypoint jwt and then we have the
// security config wherein we are configuring JWT to work with our application.