# language: pt
@aprender_cucumber
Funcionalidade: Aprender Cucumber
  Como um aluno
  Eu quero aprender a usar o Cucumber
  Para que eu possa escrever testes de aceitação legíveis e compreensíveis

  Cenário: Deve executar a especificação com sucesso
    Dado que eu criei um arquivo corretametne
    Quando executar o teste
    Então a especificação deve ser executada com sucesso

  Cenário: Deve incrementar o contador
    Dado que o contador incia-se com valor 15
    Quando eu incrementar o contador em 3
    Então o valor do contador deve ser 18

  Cenário: Deve incrementar o contador
    Dado que o contador incia-se com valor 10
    Quando eu incrementar o contador em 35
    Então o valor do contador deve ser 45

  Cenário: Deve calcular atraso no prazo de entrega
    Dado que o prazo é dia 05/07/2023
    Quando a entrega atrasar 2 dias
    Então a entrega será efetuada no dia 07/07/2023

  Cenário: Deve criar steps genéricos para estes passos
    Dado que o ticket é "AF345"
    E que o valor da passagem é R$ 230,45
    E que o nome do passageiro é "Fulano da Silva"
    E que o telefone do passageiro é "9999-9999"
    Quando criar os steps
    Então o teste vai funcionar

  Cenário: Deve reaproveitar os steps "Dado" do cenário anterior
    Dado que o ticket é "AB167"
    Dado que o ticket especial é "AB167"
    Dado que o valor da passagem é R$ 1.120,23
    Dado que o nome do passageiro é "Cicrano de Oliveira"
    Dado que o telefone do passageiro é "9888-8888"

  @ignore # podemos ter várias tags
  Cenário: Deve negar todos os steps "Dado" dos cenários anteriores
    Dado que o ticket é "CD123"
    Dado que o ticket é "AG1234"
    Dado que o valor da passagem é R$ 1.134,56
    Dado que o nome do passageiro é "Beltrano Souza Matos de Alcântara Azevedo"
    Dado que o telefone do passageiro é "1234-5678"
    Dado que o telefone do passageiro é "999-2223"