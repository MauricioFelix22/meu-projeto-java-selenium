package com.exemplo.test;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseTest {

    protected static WebDriver driver;

    @BeforeAll
    static void setUp() {
        if (driver == null) {   // <<< ISSO AQUI É A CHAVE
            System.setProperty("webdriver.chrome.driver", "C:/drivers/chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("file:///C:/projetos/sistema-completo/login.html");

        }
    }

    @AfterAll
    static void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
