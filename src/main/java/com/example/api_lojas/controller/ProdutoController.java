package com.example.api_lojas.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProdutoController {

    @GetMapping("/produtos")
    public String listarProdutos() {
        return "Produtos disponíveis: Notebook, Smartphone, Teclado";
    }

}

//Rotas criadas para o exercicio 1 (1 controller e 1 rotas)