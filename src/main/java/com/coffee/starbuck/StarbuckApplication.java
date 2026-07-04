package com.coffee.starbuck;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.TimeZone;


@SpringBootApplication
@RestController
public class StarbuckApplication {

	public static void main(String[] args) {
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Yangon"));
		SpringApplication.run(StarbuckApplication.class, args);
	}

    @GetMapping
    public String helloWorld(){
        return "Hello Spring Boot's Student";
    }
}
