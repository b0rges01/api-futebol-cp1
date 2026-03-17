package com.example.api_futebol.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TimeController {

    @GetMapping("/times")
    public String listarTimes() {
        return "Times disponíveis: Barcelona, Real Madrid, Manchester City";
    }

    @GetMapping("/times/campeao")
    public String timeCampeao() {
        return "Último campeão da Champions League: Manchester City";
    }

}

//Rotas criadas para o exercicio 1 (1 controller e 2 rotas)