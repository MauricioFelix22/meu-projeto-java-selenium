package com.exemplo.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestMethodOrder;

import com.exemplo.pageObject.ControleDeProdutoPO;
import com.exemplo.pageObject.LoginPO;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class ControleDeProdutoTest extends BaseTest {

    private LoginPO loginPage;
    private ControleDeProdutoPO controleProdutoPage;

    @BeforeAll
    void preparaTestes() {
        loginPage = new LoginPO(driver);
        loginPage.executarAcaoDeLogar("admin@admin.com", "admin@123");

        controleProdutoPage = new ControleDeProdutoPO(driver);
        assertEquals("Controle de Produtos", controleProdutoPage.obterTituloDaPagina());
    }
    @Test
public void TC001_deveAbrirModalParaCadastroAoClicarNoBotaoCriar() {

    controleProdutoPage.buttonAdicionar.click();
    //TODO: Remover esse clique assim que o sistema for corrigido.
    controleProdutoPage.buttonAdicionar.click();

    // valida o título do MODAL
    String tituloModal = controleProdutoPage.tituloModal.getText();
    assertEquals("Produto", tituloModal);
    controleProdutoPage.buttonSair.click();
    controleProdutoPage.buttonSair.click();


}

@Test
public void TC002_naoDeveSerPossivelCadastrarProdutosSemPreencherTodosOsCampos() {

    // Abre o modal
    controleProdutoPage.buttonAdicionar.click();

    // Executa ação
    controleProdutoPage.cadastrarProduto("00001", "martelo", 10, 59.90, "");

    // Validação
    assertEquals(
        "Todos os campos são obrigatórios para o cadastro!",
        controleProdutoPage.spanMensagem.getText()
    );
}

/* 
@Test
public void TC002_naoDeveSerPossivelCadastrarProdutosSemPreencherTodosOsCampos1() {

    // Abre o modal
    controleProdutoPage.buttonAdicionar.click();

    ProdutoBuilder produtoBuilder = new ProdutoBuilder();

    // Validação
    assertEquals(
        "Todos os campos são obrigatórios para o cadastro!",
        controleProdutoPage.spanMensagem.getText()
    );

    // Fecha o modal e espera desaparecer
    controleProdutoPage.fecharModal();
}
*/


@Test
public void TC003_naoDeveSerPossivelCadastrarProdutosSemPreencherTodosOsCampos1() {

    // Abre o modal
    controleProdutoPage.buttonAdicionar.click();



    // Validação
    assertEquals(
        "Todos os campos são obrigatórios para o cadastro!",
        controleProdutoPage.spanMensagem.getText()
    );

    // Fecha o modal e espera desaparecer
    controleProdutoPage.fecharModal();
}






}
