package com.tp1_spring_boot.registro_oficial_guilda;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@EnableCaching
public class RegistroOficialGuildaApplication {

	public static void main(String[] args) {
		SpringApplication.run(RegistroOficialGuildaApplication.class, args);
	}

}
