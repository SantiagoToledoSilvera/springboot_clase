package com.k4.proyecto_springboot_k4;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
public class ProyectoSpringbootK4Application {

	public static void main(String[] args) {
		SpringApplication.run(ProyectoSpringbootK4Application.class, args);
		System.out.println("Here");
	}

	@Configuration new*
	public static class MyConfiguration{
		@Bean new*
		public WebMvcConfigurer corsConfigurer(){
			return new WebMvcConfigurer() {
				@Override
				public void addCorsMappings(CorsRegistry registry) {
					registry.addMapping("/**")
							.allowedHeaders("HEAD", "GET", "POST", "DELETE", "PATCH");
				}
			};
		}
	}

}
