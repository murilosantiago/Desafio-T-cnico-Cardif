package stepdefinitions;

import io.cucumber.java.pt.*;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import utils.DataGenerator;
import static org.junit.Assert.assertTrue;

public class LoginSteps {
    WebDriver driver;
    LoginPage login;

    @Dado("que o usuário acessou a página inicial de login")
    public void acessarPaginaLogin() {
        driver = CadastroSteps.driver;
        login = new LoginPage(driver);
    }

    @Quando("clica no botão de login")
    public void clicarBotaoLogin() throws InterruptedException {
        login.clickLoginButton();
        Thread.sleep(1000);
    }

    @E("informa o nome de usuário armazenado")
    public void informarUsername() {
        login.fillUsername(DataGenerator.getUsername());
    }

    @E("informa a senha armazenada")
    public void informarSenha() {
        login.fillPassword(DataGenerator.getPassword());
    }

    @E("confirma o login")
    public void confirmarLogin() throws InterruptedException {
        login.confirmLogin();
        Thread.sleep(2000);
    }

    @Então("o sistema realiza o login e exibe o nome do usuário")
    public void validarLogin() {
        String nomeExibido = login.getLoggedUsername();
        assertTrue(nomeExibido.contains(DataGenerator.getUsername()));
    }
}