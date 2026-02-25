package com.wms.audit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class AuditWsApplication {

	public static void main(String[] args) {
		SpringApplication.run(AuditWsApplication.class, args);
	}

}
