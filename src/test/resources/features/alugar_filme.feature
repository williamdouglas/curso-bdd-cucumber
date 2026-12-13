# language: pt
@alugar_filme
Funcionalidade: Alugar Filme
  Como um usuario
  Eu quero cadastrar aluguéis de filmes
  Para controlar precos e datas de entrega

  Cenário: Deve alugar um filme com sucesso
    Dado um filme
      | estoque | 2      |
      | preco   | 3      |
      | tipo    | normal |
    Quando alugar
    Então o preço do aluguel será R$ 3
    E a data de entrega será no dia seguinte
    E o estoque do filme será 1 unidade

  Cenário: Não deve alugar um filme sem estoque
    Dado um filme com estoque de 0 unidades e que o preço do aluguel seja R$ 3
    Quando alugar
    Então não será possível por falta de estoque
    E o estoque do filme será 0 unidade

  Esquema do Cenário: Deve dar condições especiais conforme tipo de aluguel
    Dado um filme com estoque de 2 unidades e que o preço do aluguel seja R$ <preco>
    E que o tipo do aluguel seja <tipo>
    Quando alugar
    Então o preço do aluguel será R$ <valor>
    E a data de entrega será em <dias> dias
    E a pontuação recebida será de <pontos> pontos
    Exemplos:
      | preco | tipo        | valor | dias | pontos |
      | 4     | "estendido" | 8     | 3    | 2      |
      | 4     | "normal"    | 4     | 1    | 1      |
      | 10    | "estendido" | 20    | 3    | 2      |
      | 5     | "semanal"   | 15    | 7    | 3      |

#  Cenário: Deve dar condições especiais para categoria extendida
#    Dado um filme com estoque de 2 unidades e que o preço do aluguel seja R$ 4
#    E que o tipo do aluguel seja extendido
#    Quando alugar
#    Então o preço do aluguel será R$ 8
#    E a data de entrega será em 3 dias
#    E a pontuação recebida será de 2 pontos