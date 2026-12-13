package com.example.curso_bdd_cucumber;

import org.junit.platform.suite.api.BeforeSuite;
import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.IncludeTags;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import static io.cucumber.core.options.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.core.options.Constants.PLUGIN_PROPERTY_NAME;
import static io.cucumber.core.options.Constants.SNIPPET_TYPE_PROPERTY_NAME;

@Suite
@IncludeEngines("cucumber")
@SelectPackages("features")
@IncludeTags("contas")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.example.curso_bdd_cucumber.steps")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, html:target/cucumber-reports/contas.html, json:target/cucumber-reports/contas.json")
@ConfigurationParameter(key = SNIPPET_TYPE_PROPERTY_NAME, value = "camelcase")
public class ContasCucumberTest {

    @BeforeSuite
    public static void prepararContas() {
        ChromeDriver driver = new ChromeDriver();
        try {
            driver.get("https://seubarriga.wcaquino.me/login");
            driver.findElement(By.id("email")).sendKeys("a@a");
            driver.findElement(By.id("senha")).sendKeys("a");
            driver.findElement(By.tagName("button")).click();
            driver.findElement(By.linkText("reset")).click();
        } finally {
            driver.quit();
        }
    }
}
