package com.platzi_play.web.controller;


import com.platzi_play.domain.service.PlatziPlayIAService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class HelloController {

    private final String plataform;
    private final PlatziPlayIAService platziPlayIAService;

    public HelloController(@Value("${spring.application.name}") String plataform, PlatziPlayIAService platziPlayIAService) {
        this.plataform = plataform;
        this.platziPlayIAService = platziPlayIAService;
    }

    @GetMapping("/hello")
    public String sayHello() {
        return this.platziPlayIAService.generateGreeting(plataform);
    }


}
