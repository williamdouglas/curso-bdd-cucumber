package com.example.curso_bdd_cucumber.entidades;

import com.example.curso_bdd_cucumber.enuns.TipoAluguel;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
public class Aluguel {

    private Filme filme;
    private LocalDate dataAluguel;
    private LocalDate dataEntrega;
    private TipoAluguel tipoAluguel;
    private BigDecimal precoAluguel;
    private int pontuacao;

    public Aluguel(Filme filme, TipoAluguel tipoAluguel) {
        filme.retirarDoEstoque();

        this.filme = filme;
        this.tipoAluguel = tipoAluguel;
        this.precoAluguel = TipoAluguel.calcularPrecoAluguel(tipoAluguel, filme.getPrecoAluguel());
        this.dataAluguel = LocalDate.now();
        this.dataEntrega = this.dataAluguel.plusDays(tipoAluguel.getDiasEntrega());
        this.pontuacao = tipoAluguel.getPontuacao();
    }
}
