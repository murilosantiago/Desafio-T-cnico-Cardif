# language: pt
Funcionalidade: Finalizando a compra com sucesso

  Cenário: Realizar a compra com sucesso
    Dado que o usuário esteja visualizando o carrinho
    Quando seguir para a finalização da compra
    E preencher os campos "Name", "Country", "City", "Credit card", "Month" e "Year"
    E clicar no botão específico "Purchase"
    Então a compra deve ser realizada com sucesso