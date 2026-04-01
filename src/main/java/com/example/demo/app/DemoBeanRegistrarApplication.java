package com.example.demo.app;

import com.example.demo.HelloService;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoBeanRegistrarApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoBeanRegistrarApplication.class, args);
	}


	@Bean
	ApplicationRunner runner(ObjectProvider<HelloService> helloServices, ObjectProvider<String> strings) {
		return args -> {
			helloServices.orderedStream().forEach((service) -> {
				System.out.println("Invoking: " + service);
				service.sayHello("Hello World");
			});
			System.out.println("String beans:");
			strings.orderedStream().forEach(System.out::println);
		};
	}

}
