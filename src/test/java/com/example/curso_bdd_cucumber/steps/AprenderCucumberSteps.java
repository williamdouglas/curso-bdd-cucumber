package com.example.curso_bdd_cucumber.steps;

import io.cucumber.java.ParameterType;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Então;
import io.cucumber.java.pt.Quando;
import org.junit.jupiter.api.Assertions;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class AprenderCucumberSteps {

    @Dado("que eu criei um arquivo corretametne")
    public void que_eu_criei_um_arquivo_corretametne() {
    }

    @Quando("executar o teste")
    public void executar_o_teste() {
    }

    @Então("a especificação deve ser executada com sucesso")
    public void a_especificacao_deve_ser_executada_com_sucesso() {
    }

    private int contador;

    @Dado("que o contador incia-se com valor {int}")
    public void queOContadorInciaSeComValor(int arg0) {
        contador = arg0;
    }

    @Quando("eu incrementar o contador em {int}")
    public void euIncrementarOContadorEm(int arg0) {
        contador += arg0;
    }

    @Então("o valor do contador deve ser {int}")
    public void oValorDoContadorDeveSer(int arg0) {
        Assertions.assertEquals(arg0, contador);
    }

    private LocalDate entrega;

    @ParameterType("([0-9]{2}/[0-9]{2}/[0-9]{4})")
    public LocalDate data(String valor) {
        return LocalDate.parse(valor, DateTimeFormatter.ofPattern("dd/MM/uuuu"));
    }

    @Dado("que o prazo é dia {data}")
    public void queOPrazoEDia(LocalDate data) {
        entrega = data;
    }

    @Quando("a entrega atrasar {int} dias")
    public void aEntregaAtrasarDias(int arg0) {
        // Write code here that turns the phrase above into concrete actions
        entrega = entrega.plusDays(arg0);
    }

    @Então("a entrega será efetuada no dia {data}")
    public void aEntregaSeraEfetuadaNoDia(LocalDate data) {
        Assertions.assertEquals(data, entrega);
    }

    private String ticket;

    @Dado("que o ticket é {string}")
    @Dado("que o ticket especial é {string}")
    public void queOTicketE(String arg0) {
        ticket = arg0;
    }

    private BigDecimal valorPassagem;

    @Dado("que o valor da passagem é R$ {valorMonetario}")
    public void queOValorDaPassagemER$(BigDecimal arg0) {
        valorPassagem = arg0;
    }

    private String nomePassageiro;

    @Dado("que o nome do passageiro é {string}")
    public void queONomeDoPassageiroE(String arg0) {
        nomePassageiro = arg0;
    }

    private String telefonePassageiro;

    @Dado("que o telefone do passageiro é {string}")
    public void queOTelefoneDoPassageiroE(String arg0) {
        telefonePassageiro = arg0;
    }

    @Quando("criar os steps")
    public void criarOsSteps() {
        Assertions.assertNotNull(ticket);
        Assertions.assertNotNull(valorPassagem);
        Assertions.assertNotNull(nomePassageiro);
        Assertions.assertNotNull(telefonePassageiro);
    }

    @Então("o teste vai funcionar")
    public void oTesteVaiFuncionar() {
        Assertions.assertTrue(true);
    }
}
