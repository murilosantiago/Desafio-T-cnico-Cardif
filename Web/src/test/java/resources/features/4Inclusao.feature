# language: pt
Funcionalidade: Inclusão de produto no carrinho

  Cenário: Incluir monitor ASUS Full HD no carrinho com sucesso
    Dado que o usuário esteja visualizando o monitor "ASUS Full HD"
    Quando clicar no botão "Add to cart"
    Então o sistema exibe uma mensagem de sucesso da inclusão
    E o produto "ASUS Full HD" está presente no carrinho