#language: pt

#Diferença entre cenários imperativos e declarativos:
#- Cenários imperativos: descrevem passo a passo o que deve ser feito, como se
#    fosse um roteiro de instruções. Exemplo: "Dado que estou na página inicial, Quando clico no botão 'Adicionar',
#Então devo ver a mensagem de sucesso."
#- Cenários declarativos: descrevem o comportamento esperado do sistema, sem detalhar os passos específicos. Exemplo:
#"Dado que estou na página inicial, Quando adiciono uma conta, Então devo ver a mensagem de sucesso."

@contas
Funcionalidade: Cadastro de contas
  Como um usuário
  Gostaria de cadastrar contas
  Para que eu possa distribuir meu dinheiro de uma forma mais organizada

  # Inicialização dos cenários, ou seja, pré-condições para todos os cenários.
  # O que está aqui dentro será executado antes de cada cenário.

  # ====== Cenários declarativos ======
  Contexto:
    Dado que desejo adicionar uma conta
#    Quando adiciono uma conta válida
#    Então a conta é inserida com sucesso



  # ====== Cenários imperativos ======
#    Dado que estou acessando a aplicação
#    Quando informo o usuário "a@a"
#    E a senha "a"
#    E seleciono entrar
#    Então visualizo a página inicial
#    Quando seleciono Contas

  Esquema do Cenário: Deve validar regra cadastro de contas
    Quando adiciono a conta "<nome>"
#    E seleciono Adicionar
#    E informo a conta "<nome>"
#    E seleciono Salvar
#    Então a conta é inserida com sucesso
    Então recebo a mensagem "<mensagem>"
    Exemplos:
      | nome             | mensagem                           |
      | Conta de Teste   | Conta adicionada com sucesso!      |
      |                  | Informe o nome da conta            |
      | Conta de Teste   | Já existe uma conta com esse nome! |


#  Cenário: Deve inserir uma conta com sucesso
#    Dado que estou acessando a aplicação
#    Quando informo o usuário "a@a"
#    E a senha "a"
#    E seleciono entrar
#    Então visualizo a página inicial
#    Quando seleciono Contas
#    E seleciono Adicionar
#    E informo a conta "Conta de Teste"
#    E seleciono Salvar
#    Então a conta é inserida com sucesso

#  Cenário: Não deve inserir um conta sem nome
#    Dado que estou acessando a aplicação
#    Quando informo o usuário "a@a"
#    E a senha "a"
#    E seleciono entrar
#    Então visualizo a página inicial
#    Quando seleciono Contas
#    E seleciono Adicionar
#    E informo a conta ""
#    E seleciono Salvar
#    Então sou notificado que o nome da conta é obrigatório

#  Cenário: Não deve inserir uma conta com nome já existente
#    Dado que estou acessando a aplicação
#    Quando informo o usuário "a@a"
#    E a senha "a"
#    E seleciono entrar
#    Então visualizo a página inicial
#    Quando seleciono Contas
#    E seleciono Adicionar
#    E informo a conta "Conta mesmo nome"
#    E seleciono Salvar
#    Então sou notificado que já existe uma conta com esse nome