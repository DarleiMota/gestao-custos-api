package br.com.javadevweek.gestao_custos.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.javadevweek.gestao_custos.entity.Despesa;
import br.com.javadevweek.gestao_custos.useCase.CadastroDespesaUseCase;


@RestController
@RequestMapping("/gestao")
public class GestaoDespesaController {

    // Criação de Despesa teste
    @PostMapping("/create")
    public void Create(Despesa despesa) {
        CadastroDespesaUseCase cadastroDespesaUseCase = new CadastroDespesaUseCase();
        cadastroDespesaUseCase.execute(despesa);
    }
}
