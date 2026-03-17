package com.awnish.proj01greet.Controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class GreetController {

    @Value("${msg}")
    private String msg;

    @GetMapping("/greet")
    public String getMessage(){
        return msg;
    }
}
