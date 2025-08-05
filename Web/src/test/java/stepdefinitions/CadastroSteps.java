package stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.pt.*;
import org.openqa.selenium.WebDriver;
import pages.HomePage;
import pages.SignUpPage;
import utils.DataGenerator;
import utils.DriverManager;

import static org.junit.Assert.assertEquals;

public class CadastroSteps {
    HomePage home;
    SignUpPage signup;
    String username;
    String password;

public static WebDriver driver;

    @Before
    public void iniciarBrowser() {
        driver = DriverManager.getDriver();
        driver.manage().window().maximize();
        driver.get("https://demoblaze.com/");
        home = new HomePage(driver);
        signup = new SignUpPage(driver);
    }

    @Dado("que o usuário está na página inicial")
    public void usuarioNaPaginaInicial() {

    }

    @Quando("clica em {string}")
    public void clicaEmBotao(String botao) throws InterruptedException {
        if (botao.equals("Sign up")) {
            home.clickSignUp();
            Thread.sleep(1000);
        }
    }

    @E("preenche o campo {string} com {string}")
    public void preencherCampo(String campo, String valor) {
    if (campo.equals("Username")) {
        username = DataGenerator.getUsername();
    } else if (campo.equals("Password")) {
        password = DataGenerator.getPassword();
    }
    }


    @E("clica em {string} para confirmar")
    public void confirmaCadastro(String botao) {
        signup.fillForm(username, password);
        signup.confirmSignUp();
    }

    @Então("o sistema exibe mensagem de sucesso {string}")
    public void validaMensagemDeSucesso(String mensagemEsperada) throws InterruptedException {
        Thread.sleep(2000);
        String alertMsg = driver.switchTo().alert().getText();
        assertEquals(mensagemEsperada, alertMsg);
        driver.switchTo().alert().accept();
    }


}