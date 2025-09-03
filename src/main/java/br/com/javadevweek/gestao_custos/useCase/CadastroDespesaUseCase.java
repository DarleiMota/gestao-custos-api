package br.com.javadevweek.gestao_custos.useCase;

import br.com.javadevweek.gestao_custos.entity.Despesa;

public class CadastroDespesaUseCase {

    public void execute(Despesa despesa) {
        System.out.println("Despesa cadastrada: " + despesa);
    }

}
