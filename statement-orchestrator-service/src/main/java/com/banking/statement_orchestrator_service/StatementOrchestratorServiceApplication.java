package com.banking.statement_orchestrator_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class StatementOrchestratorServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(StatementOrchestratorServiceApplication.class, args);
	}

}
