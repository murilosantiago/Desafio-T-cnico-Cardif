package stepdefinitions;

import io.cucumber.java.pt.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Alert;
import pages.HomePage;
import pages.ProductPage;
import pages.CartPage;

import static org.junit.Assert.*;

public class InclusaoSteps {

    WebDriver driver = CadastroSteps.driver;
    CartPage cartPage = new CartPage(driver);
    HomePage homePage = new HomePage(driver);
    ProductPage productPage = new ProductPage(driver);


    @Dado("que o usuário esteja visualizando o monitor {string}")
    public void visualizarMonitor(String nomeProduto) {

        driver.get("https://demoblaze.com/prod.html?idp_=14");
        homePage.aguardarCarregamentoDaPagina();
    }

    @Quando("clicar no botão {string}")
    public void clicarNoBotao(String botao) {
        productPage.clicarAddToCart();
    }

    @Então("o sistema exibe uma mensagem de sucesso da inclusão")
    public void validarMensagemDeSucesso() throws InterruptedException {
        Thread.sleep(2000);
        Alert alert = driver.switchTo().alert();
        String alerta = alert.getText();
        assertTrue(alerta.contains("Product added"));
        alert.accept();
    }

    @E("o produto {string} está presente no carrinho")
    public void validarProdutoNoCarrinho(String nomeProduto) {
        driver.navigate().to("https://demoblaze.com/cart.html");
        cartPage.aguardarCarregamentoDaPagina();
        assertTrue(cartPage.verificarProdutoNoCarrinho(nomeProduto));
    }
}