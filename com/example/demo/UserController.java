package com.example.demo;

import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
public class UserController {
    @GetMapping("/hello")
    public String hello() {
        return "hello world";
    }
 @GetMapping("/wish/{username}")
    public String wish(@PathVariable String name) {
        return "hello "+name;
    }

}
