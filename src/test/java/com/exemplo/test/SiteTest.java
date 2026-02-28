package com.exemplo.test;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.exemplo.pageObject.SitePO;

public class SiteTest extends BaseTest {

    private SitePO sitePage;

    @BeforeEach
    void prepararTestes() {
        driver.get("file:///C:/Users/Adm/AppData/Local/Temp/Rar$EXa14012.32399/sistema/login.html");
        sitePage = new SitePO(driver);

    }

    @Test
    void deveClicarNoBotaoProducts() {

        
        // Clica no menu Products
        
        sitePage.menuProducts().click();

        // Pesquisa
        sitePage.inputPesquisa().sendKeys("Premium", Keys.ENTER);

        // Scroll da página
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.PAGE_DOWN).perform();
        actions.sendKeys(Keys.PAGE_DOWN).perform();

        // Localiza o texto da newsletter
WebElement textoNewsletter = driver.findElement(By.cssSelector(".searchform p"));

// Texto esperado
String textoEsperado = "Get the most recent updates from our site and be updated your self...";


String textoAtual = textoNewsletter.getText()
        .replace("\n", " ")
        .replaceAll("\\s+", " ")
        .trim();

Assertions.assertEquals(textoEsperado, textoAtual);


       
      
    }
}
