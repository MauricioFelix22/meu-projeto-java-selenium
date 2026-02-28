package com.exemplo.pageObject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class LoginPO extends BasePO {

    @FindBy(id = "email")
    public WebElement inputEmail;

    @FindBy(id = "senha")
    public WebElement inputSenha;

    @FindBy(id = "btn-entrar")
    public WebElement buttonEntrar;


    @FindBy(id = "mensagem")
    public WebElement spanMensagem;

    public LoginPO(WebDriver driver) {
        super(driver);
    }

    public String obterMensagem() {
        return spanMensagem.getText();
    }
    
    /**
     * Metodo que tenta executar a ação de logar no sistema.
     * @param email E-mail para a tentativa de login.
     * @param senha Senha para a tentativa de login.
     */
    public void executarAcaoDeLogar(String email, String senha) {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

    wait.until(ExpectedConditions.visibilityOf(inputEmail));
    inputEmail.clear();
    inputEmail.sendKeys(email);

    wait.until(ExpectedConditions.visibilityOf(inputSenha));
    inputSenha.clear();
    inputSenha.sendKeys(senha);

    // ⚠️ NÃO espere o botão — apenas clique
    buttonEntrar.click();
}

public void aguardarPaginaProdutos() {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    wait.until(ExpectedConditions.titleIs("Controle de Produtos"));
}




    public void aguardarTitulo(String tituloEsperado) {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    wait.until(ExpectedConditions.titleIs(tituloEsperado));
}


public boolean mensagemDeErroEstaVisivel() {
    return spanMensagem.isDisplayed();
}


public boolean mensagemEstaEscondida() {
    String classes = spanMensagem.getAttribute("class");
    return classes.contains("esconder");
}




}