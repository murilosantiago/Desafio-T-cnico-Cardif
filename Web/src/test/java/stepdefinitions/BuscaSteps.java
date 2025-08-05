package stepdefinitions;

import io.cucumber.java.pt.*;
import org.openqa.selenium.WebDriver;
import pages.HomePage;


import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class BuscaSteps {
    WebDriver driver;
    HomePage homePage;

    @Dado("que o usuário acessa a página de login")
    public void acessarPaginaLogin() {
        driver = CadastroSteps.driver;
        homePage = new HomePage(driver);
    }

    @Quando("acessa a categoria {string}")
    public void acessa_a_categoria(String categoria) {
        homePage.selecionarCategoria(categoria);
    }

    @Quando("localiza o produto {string}")
    public void localiza_o_produto(String nomeProduto) {
        assertTrue(homePage.verificarProdutoNaLista(nomeProduto));
    }

    @Então("o sistema exibe o produto {string} com sucesso")
    public void o_sistema_exibe_o_produto_com_sucesso(String nomeProduto) {
        homePage.clicarNoProduto(nomeProduto);
        assertEquals(nomeProduto, homePage.obterNomeDoProduto());
    }
}