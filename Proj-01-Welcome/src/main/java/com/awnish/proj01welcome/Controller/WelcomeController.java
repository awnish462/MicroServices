package com.awnish.proj01welcome.Controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class WelcomeController {

    @Value("${welcome}")
    private String welcome;

    @GetMapping("/welcome")
    public String getWelcome(){
        return welcome;
    }

}
