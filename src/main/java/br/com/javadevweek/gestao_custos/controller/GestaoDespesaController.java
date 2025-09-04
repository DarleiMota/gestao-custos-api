package br.com.javadevweek.gestao_custos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.javadevweek.gestao_custos.model.Despesa;
import br.com.javadevweek.gestao_custos.services.CadastroDespesaUseCase;


@RestController
@RequestMapping("/gestao")
public class GestaoDespesaController {

    @Autowired
    private CadastroDespesaUseCase cadastroDespesaUseCase;

    // Criação de Despesa
    @PostMapping("/create")
    public Despesa create(@RequestBody Despesa despesa) {
        return cadastroDespesaUseCase.execute(despesa);
    }
}
