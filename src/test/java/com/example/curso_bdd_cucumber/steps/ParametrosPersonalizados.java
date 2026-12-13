package com.example.curso_bdd_cucumber.steps;

import io.cucumber.java.ParameterType;

import java.math.BigDecimal;

public class ParametrosPersonalizados {

    //Pode deixar essa classe aqui. Se várias classes de passos precisarem dele, extraia para uma classe compartilhada,
    // por exemplo steps\ParametrosPersonalizados.java. Outra possibilidade é @DefaultParameterTransformer
    @ParameterType("(?:[0-9]+|[0-9]{1,3}(?:\\.[0-9]{3})+)(?:,[0-9]{2})?")
    public BigDecimal valorMonetario(String valor) {
        return new BigDecimal(valor.replace(".",    "").replace(',', '.')).setScale(2);
    }
}
