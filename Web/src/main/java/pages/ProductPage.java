package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {
    WebDriver driver;

    By nomeProduto = By.cssSelector(".name");
    By addToCartButton = By.cssSelector(".btn.btn-success.btn-lg");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public String obterNomeDoProduto() {
        return driver.findElement(nomeProduto).getText();
    }

    public void clicarAddToCart() {
        driver.findElement(By.cssSelector(".btn.btn-success.btn-lg")).click();
    }

}