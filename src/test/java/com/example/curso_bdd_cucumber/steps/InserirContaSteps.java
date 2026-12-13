package com.example.curso_bdd_cucumber.steps;

import io.cucumber.java.After;
import io.cucumber.java.PendingException;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Então;
import io.cucumber.java.pt.Quando;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class InserirContaSteps {

    private ChromeDriver driver;

    // ======== Cenários declarativos ========

    @Dado("que desejo adicionar uma conta")
    public void queDesejoAdicionarUmaConta() {
        driver = new ChromeDriver();
        driver.get("https://seubarriga.wcaquino.me/login");
        driver.findElement(By.id("email")).sendKeys("a@a");
        driver.findElement(By.id("senha")).sendKeys("a");
        driver.findElement(By.tagName("button")).click();

        By alerta = By.xpath("//div[@class='alert alert-success']");

        WebDriverWait espera = new WebDriverWait(driver, Duration.ofSeconds(5));
        espera.until(ExpectedConditions.textToBePresentInElementLocated(alerta, "Bem vindo, a!"));

        String mensagemInicial = driver.findElement(alerta).getText();
        Assertions.assertEquals("Bem vindo, a!", mensagemInicial);
        driver.findElement(By.linkText("Contas")).click();

    }

//    @Então("visualizo a página inicial")
//    public void visualizoAPáginaInicial() {
//        By alerta = By.xpath("//div[@class='alert alert-success']");
//
//        WebDriverWait espera = new WebDriverWait(driver, Duration.ofSeconds(5));
//        espera.until(ExpectedConditions.textToBePresentInElementLocated(alerta, "Bem vindo, a!"));
//
//        String mensagemInicial = driver.findElement(alerta).getText();
//        Assertions.assertEquals("Bem vindo, a!", mensagemInicial);
//    }

    @Quando("adiciono a conta {string}")
    public void adicionoAConta(String arg0) {
        driver.findElement(By.linkText("Adicionar")).click();
        driver.findElement(By.id("nome")).sendKeys(arg0);
        driver.findElement(By.id("nome")).sendKeys(arg0);
        driver.findElement(By.tagName("button")).click();
    }

    // ======== Cenários imperativos ========

//    @Então("a conta é inserida com sucesso")
//    public void aContaÉInseridaComSucesso() {
//        By alerta = By.xpath("//div[starts-with(@class,'alert alert-')]");
//
//        WebDriverWait espera = new WebDriverWait(driver, Duration.ofSeconds(5));
//        espera.until(ExpectedConditions.textToBePresentInElementLocated(alerta, "Conta adicionada com sucesso!"));
//    }

//    @Dado("que estou acessando a aplicação")
//    public void queEstouAcessandoAAplicação() {
//        driver = new ChromeDriver();
//        driver.get("https://seubarriga.wcaquino.me/login");
//    }
//
//    @Quando("informo o usuário {string}")
//    public void informoOUsuário(String arg0) {
//        driver.findElement(By.id("email")).sendKeys(arg0);
//    }
//
//    @E("a senha {string}")
//    public void aSenha(String arg0) {
//        driver.findElement(By.id("senha")).sendKeys(arg0);
//    }
//
//    @E("seleciono entrar")
//    public void selecionoEntrar() {
//        driver.findElement(By.tagName("button")).click();
//    }

//    @Então("visualizo a página inicial")
//    public void visualizoAPáginaInicial() {
//        String mensagemInicial = driver.findElement(By.xpath("//div[@class='alert alert-success']")).getText();
//        Assertions.assertEquals("Bem vindo, a!", mensagemInicial);
//    }

//    @Quando("seleciono Contas")
//    public void selecionoContas() {
//        driver.findElement(By.linkText("Contas")).click();
//    }
//
//
//    @E("seleciono Adicionar")
//    public void selecionoAdicionar() {
//        driver.findElement(By.linkText("Adicionar")).click();
//    }
//
//    @E("informo a conta {string}")
//    public void informoAConta(String arg0) {
//        driver.findElement(By.id("nome")).sendKeys(arg0);
//    }
//
//    @E("seleciono Salvar")
//    public void selecionoSalvar() {
//        driver.findElement(By.tagName("button")).click();
//    }

//    @Então("a conta é inserida com sucesso")
//    public void aContaÉInseridaComSucesso() {
//        String mensagemInicial = driver.findElement(By.xpath("//div[@class='alert alert-success']")).getText();
//        Assertions.assertEquals("Conta adicionada com sucesso!", mensagemInicial);
//    }
//
//    @Então("sou notificado que o nome da conta é obrigatório")
//    public void souNotificadoQueONomeDaContaÉObrigatório() {
//        String mensagemInicial = driver.findElement(By.xpath("//div[@class='alert alert-danger']")).getText();
//        Assertions.assertEquals("Informe o nome da conta", mensagemInicial);
//    }

//    // necessário executar o teste 1 para preencher o banco de dados com a conta "Conta mesmo nome" e depois executar o
//    // teste 2 para verificar se a validação funciona
//    // Os testes devem ser independentes. A execução ou não execução não deve influenciar o resultado do outro. Para
//    // isso, é necessário limpar o banco de dados antes de cada teste. Isso pode ser feito com a anotação @Before,
//    // que executa um método antes de cada teste. No caso, o método limparBanco() limpa o banco de dados antes de cada
//    // teste.
//    @Então("sou notificado que já existe uma conta com esse nome")
//    public void souNotificadoQueJáExisteUmaContaComEsseNome() {
//        String mensagemInicial = driver.findElement(By.xpath("//div[@class='alert alert-danger']")).getText();
//        Assertions.assertEquals("Já existe uma conta com esse nome!", mensagemInicial);
//    }

//    @Before
//    public void sleep() throws InterruptedException {
//        System.out.println("Iniciando teste...");
//        Thread.sleep(2000);
//    }

    @After("@contas")
    public void fecharBrowser() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
        System.out.println("Finalizando teste...");
    }

    @Então("recebo a mensagem {string}")
    public void receboAMensagem(String mensagem) {
        By alerta = By.xpath("//div[starts-with(@class,'alert alert-')]");

        WebDriverWait espera = new WebDriverWait(driver, Duration.ofSeconds(5));
        espera.until(ExpectedConditions.textToBePresentInElementLocated(alerta, mensagem));
    }

}
