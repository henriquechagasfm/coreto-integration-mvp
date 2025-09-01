package br.gov.emprel.coreto;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class CoretoApplication {
    public static void main(String[] args) {
        SpringApplication.run(CoretoApplication.class, args);
    }
}