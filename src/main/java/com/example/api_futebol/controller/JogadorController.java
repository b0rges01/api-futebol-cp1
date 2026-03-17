package com.example.api_futebol.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class JogadorController {

    @GetMapping("/jogadores")
    public String listarJogadores() {
        return "Jogadores famosos: Messi, Cristiano Ronaldo, Mbappe";
    }

}
//Rotas criadas para o exercicio 1 (1 controller e 1 rotas)