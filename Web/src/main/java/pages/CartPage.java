package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage {
    WebDriver driver;

    By produtoCarrinho = By.cssSelector(".success td:nth-child(2)");
    By deleteButton = By.xpath("//a[text()='Delete']");
    By orderButton = By.cssSelector("button.btn.btn-success");
    By purchaseButton = By.xpath("//button[text()='Purchase']");
    By campoName = By.id("name");
    By campoCountry = By.id("country");
    By campoCity = By.id("city");
    By campoCard = By.id("card");
    By campoMonth = By.id("month");
    By campoYear = By.id("year");
    By mensagemSucesso = By.cssSelector(".sweet-alert.showSweetAlert.visible h2");




    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public void aguardarCarregamentoDaPagina() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void clicarBotaoDelete() {
        driver.findElement(deleteButton).click();
    }

        public void clicarBotaoOrder() {
        driver.findElement(orderButton).click();
    }

            public void clicarBotaoPurchase() {
        driver.findElement(purchaseButton).click();
    }

    public boolean verificarProdutoNoCarrinho(String nomeProduto) {
        List<WebElement> produtos = driver.findElements(produtoCarrinho);
        for (WebElement produto : produtos) {
            if (produto.getText().equalsIgnoreCase(nomeProduto)) {
                return true;
            }
        }
        return false;
    }

    public void fillForm(String name, String country, String city, String creditCard, String month, String year) {
        driver.findElement(campoName).sendKeys(name);
        driver.findElement(campoCountry).sendKeys(country);
        driver.findElement(campoCity).sendKeys(city);
        driver.findElement(campoCard).sendKeys(creditCard);
        driver.findElement(campoMonth).sendKeys(month);
        driver.findElement(campoYear).sendKeys(year);
    }


    public boolean validarMensagemSucesso() {
        return driver.findElement(mensagemSucesso).getText().contains("Thank you for your purchase!");
    }


}