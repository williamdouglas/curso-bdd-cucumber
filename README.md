# Execução dos testes Cucumber

O projeto requer Java 25. No PowerShell, use o Maven Wrapper:

```powershell
# Somente os cenários de contas
.\mvnw.cmd "-Dtest=ContasCucumberTest" test

# Somente os cenários de aluguel de filme
.\mvnw.cmd "-Dtest=RunCucumberTest" "-Dcucumber.filter.tags=@alugar_filme and not @ignore and not @wip" test

# Todas as funcionalidades Cucumber
.\mvnw.cmd "-Dtest=RunCucumberTest,ContasCucumberTest" test
```

`ContasCucumberTest` executa as features marcadas com `@contas` e faz o reset
uma vez antes da suíte. `RunCucumberTest` executa as demais features, sem reset.
Por padrão, cenários `@ignore` e `@wip` são excluídos. Ao informar
`cucumber.filter.tags`, inclua essas exclusões na expressão se ainda forem necessárias.
Os relatórios das duas suítes ficam em `target\cucumber-reports`.

O reset altera dados da conta usada no site; execute a suíte de contas apenas em
um ambiente de testes controlado. Um reset por suíte não garante o isolamento
dos cenários: cada um deve preparar os dados de que precisa e não depender da
ordem de execução. Evite execuções simultâneas que compartilhem a mesma conta.
