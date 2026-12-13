package com.example.curso_bdd_cucumber;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.ExcludeTags;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.core.options.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.core.options.Constants.PLUGIN_PROPERTY_NAME;
import static io.cucumber.core.options.Constants.SNIPPET_TYPE_PROPERTY_NAME;

// Declara esta classe como uma suíte de testes do JUnit Platform.
@Suite
// Usa o mecanismo do Cucumber para descobrir e executar os cenários.
@IncludeEngines("cucumber")
// Procura os arquivos .feature no pacote de recursos "features".
@SelectPackages("features")
// Exclui cenários com a tag @contas, executados pela suíte ContasCucumberTest.
@ExcludeTags("contas")
// Indica o pacote que contém as definições dos passos e os hooks do Cucumber.
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.example.curso_bdd_cucumber.steps")
// Exibe os cenários no console e gera relatórios HTML e JSON nos caminhos indicados.
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, html:target/cucumber-reports/geral.html, json:target/cucumber-reports/geral.json")
// Usa nomes de métodos em camelCase nas sugestões para passos ainda não implementados.
@ConfigurationParameter(key = SNIPPET_TYPE_PROPERTY_NAME, value = "camelcase")
public class RunCucumberTest {
}
