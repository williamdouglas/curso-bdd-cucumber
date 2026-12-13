package com.example.curso_bdd_cucumber.enuns;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;

@AllArgsConstructor
@Getter
public enum TipoAluguel {

    NORMAL("comum", BigDecimal.valueOf(1), 1, 1),
    ESTENDIDO("estendido", BigDecimal.valueOf(2), 3, 2),
    SEMANAL("semanal", BigDecimal.valueOf(3), 7, 3);

    private final String tipo;
    private final BigDecimal multiplicadorPreco;
    private final int diasEntrega;
    private final int pontuacao;

    public static BigDecimal calcularPrecoAluguel(TipoAluguel tipoAluguel, BigDecimal precoBase) {
        return precoBase.multiply(tipoAluguel.getMultiplicadorPreco());
    }
}
