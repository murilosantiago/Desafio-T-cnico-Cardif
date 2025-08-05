# language: pt

Funcionalidade: Busca de produtos

  Cenário: Buscar por monitor ASUS Full HD
    Dado que o usuário acessa a página de login
    Quando acessa a categoria "Monitors"
    E localiza o produto "ASUS Full HD"
    Então o sistema exibe o produto "ASUS Full HD" com sucesso