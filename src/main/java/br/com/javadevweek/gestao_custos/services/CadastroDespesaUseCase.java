package br.com.javadevweek.gestao_custos.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.javadevweek.gestao_custos.model.Despesa;
import br.com.javadevweek.gestao_custos.repository.DespesaRepository;

@Service
public class CadastroDespesaUseCase {

    @Autowired
    private DespesaRepository despesaRepository;

    public Despesa execute(Despesa despesa) {

        despesa = despesaRepository.save(despesa);
        return despesa;
    }
}
