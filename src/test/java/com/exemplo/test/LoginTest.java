package com.exemplo.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestMethodOrder;

import com.exemplo.pageObject.LoginPO;



@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class LoginTest extends BaseTest {

    private LoginPO loginPage;
    


    @BeforeAll
    void prepararTestes() {
        loginPage = new LoginPO(driver);
    }

    @Test
    @Order(1)
    public void TC001_naoDeveLogarComEmailESenhaVazios() {

        loginPage.executarAcaoDeLogar("", "");

        String mensagem = loginPage.obterMensagem();

        assertEquals("E-mail ou senha inválidos", mensagem);
    }

    @Test
    @Order(2)
    public void TC002_naoDeveLogarComEmailIncorretoESenhaVazio() {

        loginPage.executarAcaoDeLogar("teste", "");

        String mensagem = loginPage.obterMensagem();

        assertEquals("E-mail ou senha inválidos", mensagem);
    }

    @Test
    @Order(3)
    public void TC003_naoDeveLogarComEmailVazioESenhaIncorreta() {

        loginPage.executarAcaoDeLogar("", "teste");

        String mensagem = loginPage.obterMensagem();

        assertEquals("E-mail ou senha inválidos", mensagem);
    }

@Test
@Order(4)
public void TC004_DeveLogarComEmailESenhaCorreta() {

    loginPage.executarAcaoDeLogar("admin@admin.com", "admin@123");

    loginPage.aguardarPaginaProdutos();

    assertEquals("Controle de Produtos", loginPage.obterTituloDaPagina());
}



}