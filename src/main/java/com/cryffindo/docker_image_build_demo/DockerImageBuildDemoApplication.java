package com.cryffindo.docker_image_build_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;   // <-- missing
import org.springframework.web.bind.annotation.RestController; // <-- missing

@RestController
@SpringBootApplication
public class DockerImageBuildDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DockerImageBuildDemoApplication.class, args);
    }

    @GetMapping("/")
    public String hello() {
        return "<h1> Hello User!! Welcome to the application built by Saran </h1>";
    }
}
