package com.example.curso_bdd_cucumber.services;

import com.example.curso_bdd_cucumber.entidades.Aluguel;
import com.example.curso_bdd_cucumber.entidades.Filme;
import com.example.curso_bdd_cucumber.enuns.TipoAluguel;
import org.springframework.stereotype.Service;

@Service
public class AluguelService {

    public Aluguel alugarFilme(Filme filme, TipoAluguel tipoAluguel) {
        return new Aluguel(filme, tipoAluguel);
    }
}

