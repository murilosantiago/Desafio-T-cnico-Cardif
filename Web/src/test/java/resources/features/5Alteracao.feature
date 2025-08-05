# language: pt
Funcionalidade: Alterar produto no carrinho

  Cenário: Realizar exclusão de produto no carrinho
    Dado que o usuário esteja visualizando o carrinho
    Quando clicar no botão específico "Delete"
    Então o produto "ASUS Full HD" deve ser excluído com sucesso
  
  Cenário: Realizar inclusão de novo produto no carrinho
    Dado que o usuário acessa a página de login
    Quando acessa a categoria "Laptops"
    E localiza o produto "Sony vaio i5"
    E o sistema exibe o produto "Sony vaio i5" com sucesso
    E clicar no botão "Add to cart"
    Então o sistema exibe uma mensagem de sucesso da inclusão
    E o produto "Sony vaio i5" está presente no carrinho
