package com.atividade.gestaoacoes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class GestaoacoesApplication {

	public static void main(String[] args) {
		SpringApplication.run(GestaoacoesApplication.class, args);
	}
}