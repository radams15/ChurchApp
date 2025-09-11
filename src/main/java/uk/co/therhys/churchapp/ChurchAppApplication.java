package uk.co.therhys.churchapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@SpringBootApplication()
public class ChurchAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(ChurchAppApplication.class, args);
    }

}
