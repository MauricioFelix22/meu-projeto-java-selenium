package com.exemplo.pageObject;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public abstract class BasePO {

    protected WebDriver driver;

    public BasePO(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    protected void escrever(WebElement input, String texto) {
        input.clear();
        input.sendKeys(texto);
        input.sendKeys(Keys.TAB);
    }

    public String obterTituloDaPagina() {
        return driver.getTitle();
    }
}
