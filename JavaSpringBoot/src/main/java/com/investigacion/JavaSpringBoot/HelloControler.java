package com.investigacion.JavaSpringBoot;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloControler {
    private final String plataform;
    private final SpringAiService aiService;

    public HelloControler(@Value("${spring.application.name}")String plataform, SpringAiService aiService) {
        this.plataform = plataform;
        this.aiService = aiService;
    }

    @GetMapping("/")
    public String hello(){
        return this.aiService.generateResponse(plataform);
    }
}
