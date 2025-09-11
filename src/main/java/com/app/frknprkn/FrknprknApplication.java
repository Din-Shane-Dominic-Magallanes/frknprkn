package com.app.frknprkn;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class FrknprknApplication {

	public static void main(String[] args) {
        SpringApplication.run(FrknprknApplication.class, args);
	}

}
