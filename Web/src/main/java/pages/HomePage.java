package pages;
import org.openqa.selenium.By; import org.openqa.selenium.WebDriver; import org.openqa.selenium.WebElement; import java.util.List;
public class HomePage { WebDriver driver;
By signUpButton = By.id("signin2");
By categorias = By.cssSelector(".list-group-item");
By produtos = By.cssSelector(".card-title a");
By nomeProdutoDetalhe = By.cssSelector(".name");

public HomePage(WebDriver driver) {
    this.driver = driver;
}

public void clickSignUp() {
    driver.findElement(signUpButton).click();
}

public void aguardarCarregamentoDaPagina() {
    try {
        Thread.sleep(2000);
    } catch (InterruptedException e) {
        e.printStackTrace();
    }
}

public void selecionarCategoria(String nomeCategoria) {
    List<WebElement> listaCategorias = driver.findElements(categorias);
    for (WebElement categoria : listaCategorias) {
        if (categoria.getText().equalsIgnoreCase(nomeCategoria)) {
            categoria.click();
            break;
        }
    }
    aguardarCarregamentoDaPagina();
}

public boolean verificarProdutoNaLista(String nomeProduto) {
    List<WebElement> listaProdutos = driver.findElements(produtos);
    for (WebElement produto : listaProdutos) {
        if (produto.getText().equalsIgnoreCase(nomeProduto)) {
            return true;
        }
    }
    return false;
}

public void clicarNoProduto(String nomeProduto) {
    List<WebElement> listaProdutos = driver.findElements(produtos);
    for (WebElement produto : listaProdutos) {
        if (produto.getText().equalsIgnoreCase(nomeProduto)) {
            produto.click();
            break;
        }
    }
    aguardarCarregamentoDaPagina();
}

public String obterNomeDoProduto() {
    return driver.findElement(nomeProdutoDetalhe).getText();
}
}
