// package com.example.jenkins.jenkis;

// import org.springframework.boot.SpringApplication;
// import org.springframework.boot.autoconfigure.SpringBootApplication;

// @SpringBootApplication
// public class JenkisApplication {

// 	public static void main(String[] args) {
// 		SpringApplication.run(JenkisApplication.class, args);

// 		System.out.println("hello jenkins");
// 	}

// }
package com.example.jenkins.jenkis;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class JenkisApplication {

    public static void main(String[] args) {
        SpringApplication.run(JenkisApplication.class, args);
        System.out.println("hello jenkins");
    }
}

@RestController
class WelcomeController {

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome Jenkins";
    }
}
