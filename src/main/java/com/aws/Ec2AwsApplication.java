package com.aws;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class Ec2AwsApplication {

	public static void main(String[] args) {
		SpringApplication.run(Ec2AwsApplication.class, args);
	}
	
	@GetMapping("/welcome")
	public String getMsg() {
		return "Welcome to AWS Ec2";
	}

}
