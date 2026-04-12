package com.example.springboot_docker_test.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class SpringbootDockerTestApplication {

    @GetMapping("/message")
    public String getMessage() {
        return "Is that Running";
    }

    public static void main(String[] args) {
        SpringApplication.run(SpringbootDockerTestApplication.class, args);
    }

}
