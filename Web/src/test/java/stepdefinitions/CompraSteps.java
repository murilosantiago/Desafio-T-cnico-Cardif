package stepdefinitions;

import io.cucumber.java.pt.*;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;

public class CompraSteps {

    WebDriver driver = CadastroSteps.driver;
    CartPage cartPage = new CartPage(driver);
    HomePage homePage = new HomePage(driver);
    ProductPage productPage = new ProductPage(driver);

    @Quando("seguir para a finalização da compra")
    public void clicarBotaoOrder() {
        cartPage.clicarBotaoOrder();
        cartPage.aguardarCarregamentoDaPagina();
    }


    @E("preencher os campos {string}, {string}, {string}, {string}, {string} e {string}")
    public void preencherCamposDaCompra(String name, String country, String city, String creditCard, String month, String year) {
        cartPage.fillForm("Maria", "Brasil", "São Paulo", "9999 8888 7777 666 5555", "12", "2027");
    }   


    @E("clicar no botão específico \"Purchase\"")
    public void clicarBotaoPurchase() {
        cartPage.clicarBotaoPurchase();
        cartPage.aguardarCarregamentoDaPagina();
    }

    
    @Então("a compra deve ser realizada com sucesso")
    public void validarCompraComSucesso() {
        Assert.assertTrue("Thank you for your purchase!", cartPage.validarMensagemSucesso());
    }


}