package com.example.curso_bdd_cucumber.entidades;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class Filme {
    private BigDecimal precoAluguel;
    private int estoque;

    public void retirarDoEstoque() {
        if (this.estoque == 0) {
            throw new IllegalStateException("Filme sem estoque disponível!");
        }

        this.estoque--;
    }
}
