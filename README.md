# Curso BDD com Cucumber

Projeto de estudo criado para praticar **BDD (Behavior-Driven Development)** com
**Cucumber**, escrevendo especificações em **Gherkin** (em português) e automatizando-as
com Java, JUnit 5 e Selenium WebDriver.

O objetivo não é entregar uma aplicação, e sim exercitar os conceitos de BDD: descrever
o comportamento esperado em linguagem de negócio, transformar essa descrição em testes
executáveis e manter os cenários legíveis para qualquer pessoa do time.

## O que é praticado

| Conceito | Onde ver |
|----------|----------|
| Estrutura de uma `Funcionalidade` com narrativa (Como / Eu quero / Para) | todas as features |
| Gherkin em português (`# language: pt`) e palavras-chave `Dado`, `Quando`, `Então`, `E` | todas as features |
| `Cenário`, `Esquema do Cenário` e tabela de `Exemplos` | [alugar_filme.feature](src/test/resources/features/alugar_filme.feature), [inserir_conta.feature](src/test/resources/features/inserir_conta.feature) |
| `Contexto` (pré-condição comum a todos os cenários) | [inserir_conta.feature](src/test/resources/features/inserir_conta.feature) |
| `DataTable` como entrada de um passo | [alugar_filme.feature](src/test/resources/features/alugar_filme.feature) |
| Cucumber Expressions (`{int}`, `{string}`) e passos reutilizáveis | [AprenderCucumberSteps.java](src/test/java/com/example/curso_bdd_cucumber/steps/AprenderCucumberSteps.java) |
| Tipos de parâmetro personalizados com `@ParameterType` (datas e valores monetários) | [ParametrosPersonalizados.java](src/test/java/com/example/curso_bdd_cucumber/steps/ParametrosPersonalizados.java) |
| Tags (`@contas`, `@alugar_filme`, `@ignore`...) para organizar e filtrar a execução | features e classes de suíte |
| Hooks (`@After`) e preparação de suíte (`@BeforeSuite`) | [InserirContaSteps.java](src/test/java/com/example/curso_bdd_cucumber/steps/InserirContaSteps.java), [ContasCucumberTest.java](src/test/java/com/example/curso_bdd_cucumber/ContasCucumberTest.java) |
| Cenários **imperativos** x **declarativos** | comentários em [inserir_conta.feature](src/test/resources/features/inserir_conta.feature) |
| Testes de aceitação web com Selenium | [InserirContaSteps.java](src/test/java/com/example/curso_bdd_cucumber/steps/InserirContaSteps.java) |
| Relatórios HTML e JSON do Cucumber | `target\cucumber-reports` |

## Funcionalidades especificadas

- **Aprender Cucumber** ([aprender_cucumber.feature](src/test/resources/features/aprender_cucumber.feature)) —
  primeiros passos: contador, cálculo de prazo de entrega com datas e reaproveitamento de
  passos genéricos (ticket, valor da passagem, passageiro).
- **Alugar Filme** ([alugar_filme.feature](src/test/resources/features/alugar_filme.feature)) —
  regras de negócio de um aluguel (estoque, preço, data de entrega e pontuação por tipo de
  aluguel: normal, estendido e semanal), implementadas em
  [AluguelService.java](src/main/java/com/example/curso_bdd_cucumber/services/AluguelService.java)
  e nas entidades de `src/main`.
- **Cadastro de contas** ([inserir_conta.feature](src/test/resources/features/inserir_conta.feature)) —
  testes de aceitação de ponta a ponta na aplicação de exemplo
  [Seu Barriga](https://seubarriga.wcaquino.me), via Selenium e Chrome.

## Tecnologias

- Java 25
- Spring Boot 4
- Cucumber 8 (`cucumber-java` + `cucumber-junit-platform-engine`)
- JUnit 5 / JUnit Platform Suite
- Selenium WebDriver 4
- Lombok
- Maven (via Maven Wrapper)

## Estrutura

```text
src
├── main/java/.../curso_bdd_cucumber
│   ├── entidades/         # Filme, Aluguel
│   ├── enuns/             # TipoAluguel
│   └── services/          # AluguelService
└── test
    ├── java/.../curso_bdd_cucumber
    │   ├── RunCucumberTest.java     # suíte geral (todas as features, exceto @contas)
    │   ├── ContasCucumberTest.java  # suíte das features @contas (Selenium)
    │   └── steps/                   # step definitions e tipos de parâmetro
    └── resources/features/          # arquivos .feature em Gherkin
```

## Pré-requisitos

- JDK 25
- Google Chrome instalado, apenas para a suíte de contas (o Selenium Manager baixa o
  driver automaticamente)
- Acesso à internet para a suíte de contas

## Execução dos testes

No PowerShell, use o Maven Wrapper:

```powershell
# Suíte geral (Aprender Cucumber e Alugar Filme)
.\mvnw.cmd "-Dtest=RunCucumberTest" test

# Somente os cenários de aluguel de filme
.\mvnw.cmd "-Dtest=RunCucumberTest" "-Dcucumber.filter.tags=@alugar_filme" test

# Suíte geral ignorando cenários marcados com @ignore
.\mvnw.cmd "-Dtest=RunCucumberTest" "-Dcucumber.filter.tags=not @ignore" test

# Somente os cenários de contas (Selenium)
.\mvnw.cmd "-Dtest=ContasCucumberTest" test

# Todas as funcionalidades Cucumber
.\mvnw.cmd "-Dtest=RunCucumberTest,ContasCucumberTest" test
```

- `RunCucumberTest` executa todas as features, exceto as marcadas com `@contas`.
- `ContasCucumberTest` executa apenas as features marcadas com `@contas` e faz um reset
  dos dados da conta uma vez antes da suíte.
- Nenhuma tag é excluída por padrão além da separação por `@contas`. Para pular cenários
  como `@ignore` ou `@wip`, use `cucumber.filter.tags` com uma expressão como
  `not @ignore and not @wip`.
- Os relatórios HTML e JSON das duas suítes ficam em `target\cucumber-reports`.

### Cuidados com a suíte de contas

O reset altera dados da conta usada no site; execute a suíte de contas apenas em um
ambiente de testes controlado. Um reset por suíte não garante o isolamento dos cenários:
cada um deve preparar os dados de que precisa e não depender da ordem de execução. Evite
execuções simultâneas que compartilhem a mesma conta.
