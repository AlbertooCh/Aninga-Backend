package com.aninga.aninga_backend;

import com.aninga.aninga_backend.auth.jwt.JwtProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
@EnableConfigurationProperties(JwtProperties.class)
public class AningaBackendApplication {
	public static void main(String[] args) {
		SpringApplication.run(AningaBackendApplication.class, args);
	}

}
