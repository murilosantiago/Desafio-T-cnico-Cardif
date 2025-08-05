# language: pt

Funcionalidade: Cadastro de novo usuário

Cenário: Cadastro de novo usuário
  Dado que o usuário está na página inicial
  Quando clica em "Sign up"
  E preenche o campo "Username" com "MSTeste"
  E preenche o campo "Password" com "MSTeste"
  E clica em "Sign up" para confirmar
  Então o sistema exibe mensagem de sucesso "Sign up successful."