package com.example.api_lojas.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LojaController {

    @GetMapping("/lojas")
    public String listarLojas() {
        return "Lojas disponíveis: Loja Centro, Loja Shopping, Loja Online";
    }

    @GetMapping("/lojas/destaque")
    public String lojaDestaque() {
        return "Loja destaque do mês: Loja Shopping";
    }

}

//Rotas criadas para o exercicio 1 (1 controller e 2 rotas)