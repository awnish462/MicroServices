package com.awnish.controller;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api")
public class CircuitBreakerController {
    private RestTemplate restTemplate;

    public CircuitBreakerController(RestTemplate restTemplate){
        this.restTemplate=restTemplate;
    }

    @GetMapping("/circuit-breaker")
    @CircuitBreaker(name = "greet-app",fallbackMethod = "getDataFallback")
    public String getData(){
      ResponseEntity<String> response =restTemplate.exchange("http://localhost:8081/greet-app/api/greet", HttpMethod.GET,null,String.class);
        return response.getBody();
    }


    public String getDataFallback(Exception e){
        return "fallback method";
    }
}
