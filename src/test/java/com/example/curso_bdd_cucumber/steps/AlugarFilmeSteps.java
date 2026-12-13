package com.example.curso_bdd_cucumber.steps;

import com.example.curso_bdd_cucumber.entidades.Aluguel;
import com.example.curso_bdd_cucumber.entidades.Filme;
import com.example.curso_bdd_cucumber.enuns.TipoAluguel;
import com.example.curso_bdd_cucumber.services.AluguelService;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Então;
import io.cucumber.java.pt.Quando;
import org.junit.jupiter.api.Assertions;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

public class AlugarFilmeSteps {

    private Filme filme;
    private Aluguel aluguel;
    private TipoAluguel tipoAluguel;
    private final AluguelService aluguelService = new AluguelService();
    private IllegalStateException erroAluguel;

    @Dado("um filme")
    public void umFilme(DataTable dataTable) {
        Map<String, String> data = dataTable.asMap(String.class, String.class);

        int estoque = Integer.parseInt(data.get("estoque"));
        BigDecimal preco = new BigDecimal(data.get("preco"));
        String tipo = data.get("tipo");

        filme = new Filme(preco, estoque);
        tipoAluguel = TipoAluguel.valueOf(tipo.toUpperCase());
    }

    @Dado("um filme com estoque de {int} unidades e que o preço do aluguel seja R$ {valorMonetario}")
    public void umFilmeComEstoqueEPreco(int estoque, BigDecimal preco) {
        filme = new Filme(preco, estoque);
    }

    @Quando("alugar")
    public void alugar() {
        try {
            aluguel = aluguelService.alugarFilme(filme, tipoAluguel);
        } catch (IllegalStateException e) {
            erroAluguel = e;
        }
    }

    @Então("o preço do aluguel será R$ {valorMonetario}")
    public void oPreçoDoAluguelSeráR$(BigDecimal preco) {
        Assertions.assertEquals(0, preco.compareTo(aluguel.getPrecoAluguel()));
    }

    @E("a data de entrega será no dia seguinte")
    public void aDataDeEntregaSeráNoDiaSeguinte() {
        Assertions.assertEquals(LocalDate.now().plusDays(1), aluguel.getDataEntrega());
    }

    @E("o estoque do filme será {int} unidade(s)")
    public void oEstoqueDoFilmeSerá(int estoque) {
        if (aluguel == null) {
            Assertions.assertEquals(estoque, filme.getEstoque());
        } else {
            Assertions.assertEquals(estoque, aluguel.getFilme().getEstoque());
        }
    }

    @Então("não será possível por falta de estoque")
    public void nãoSeráPossívelPorFaltaDeEstoque() {
        Assertions.assertNotNull(erroAluguel);
        Assertions.assertEquals("Filme sem estoque disponível!", erroAluguel.getMessage());
    }

    @E("que o tipo do aluguel seja {string}")
    public void queOTipoDoAluguelSeja(String tipo) {
        tipoAluguel = TipoAluguel.valueOf(tipo.toUpperCase());
    }

    @E("a data de entrega será em {int} dias")
    public void aDataDeEntregaSeráEmDias(int arg0) {
        Assertions.assertEquals(LocalDate.now().plusDays(arg0), aluguel.getDataEntrega());
    }

    @E("a pontuação recebida será de {int} pontos")
    public void aPontuaçãoRecebidaSeráDePontos(int arg0) {
        Assertions.assertEquals(arg0, aluguel.getPontuacao());
    }
}
