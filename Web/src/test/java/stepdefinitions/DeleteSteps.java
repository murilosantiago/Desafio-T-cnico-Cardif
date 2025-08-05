package stepdefinitions;

import io.cucumber.java.pt.*;


import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;

public class DeleteSteps {

    WebDriver driver = CadastroSteps.driver;
    CartPage cartPage = new CartPage(driver);
    HomePage homePage = new HomePage(driver);
    ProductPage productPage = new ProductPage(driver);

    @Dado("que o usuário esteja visualizando o carrinho")
    public void visualizarCarrinho() {
        driver.navigate().to("https://demoblaze.com/cart.html");
        cartPage = new CartPage(driver);
        cartPage.aguardarCarregamentoDaPagina();
    }
 
    @Quando("clicar no botão específico \"Delete\"")
    public void clicarBotaoDelete() {
        cartPage.clicarBotaoDelete();
        cartPage.aguardarCarregamentoDaPagina();
    }

    @Então("o produto {string} deve ser excluído com sucesso")
    public void produtoExcluidoComSucesso(String nomeProduto) {
        Assert.assertFalse(cartPage.verificarProdutoNoCarrinho(nomeProduto));
    }
}