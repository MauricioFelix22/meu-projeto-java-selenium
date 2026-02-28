package com.exemplo.pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SitePO {

    private WebDriver driver;
    private WebElement inputPesquisa;
    private WebElement divResultadoPesquisa;

    public SitePO(WebDriver driver) {
        this.driver = driver;
    }

    // Campo de pesquisa
    public WebElement inputPesquisa() {
        return driver.findElement(By.id("search_product")); 
    }

    // Menu Products
    public WebElement menuProducts() {
        return driver.findElement(By.cssSelector("a[href='/products']"));


    }
    /**
     * Metodo que ira efetuar uma pesquisa no google baseando no texto informado e concluindo com enter.
     * @param texto Texto a ser pesquisado. 
     */
    public void pesquisar(String texto){
        inputPesquisa.sendKeys(texto + Keys.ENTER);
    }
    /**
     * Metodo que retorna o resultado aproximado da pesquisa.
     * @return Retorna o resultado da pesquisa.
     */
    public String obterResultadoDaPesquisa(){
        return divResultadoPesquisa.getText();

    }






}
