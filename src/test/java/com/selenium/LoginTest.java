package com.selenium;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class LoginTest {

    WebDriver driver;

    @BeforeEach
    public void configurar() {

        ChromeOptions options = new ChromeOptions();

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();

        driver.manage().deleteAllCookies();

        driver.manage().timeouts()
              .implicitlyWait(Duration.ofSeconds(10));

        String ruta = getClass()
            .getClassLoader()
            .getResource("login_acmebank.html")
            .toExternalForm();

        driver.get(ruta);
    }
/*
    @AfterEach
    public void cerrar() {
        if (driver != null) {
            driver.quit();
        }
    }
*/    
    @Test
    public void comprobarConfiguracion() {

        assertEquals(
            "ACME Bank - Login",
            driver.getTitle()
        );
    }
    
    @Test
    public void loginExitoso() {
        driver.findElement(By.id("username"))
              .sendKeys("admin");

        driver.findElement(By.id("password"))
              .sendKeys("12345");

        driver.findElement(By.id("loginBtn"))
              .click();

        String mensaje = driver
            .findElement(By.id("mensaje"))
            .getText();

        assertEquals("Bienvenido, admin", mensaje);
    }
    
    @Test
    public void loginCredencialesInvalidas() {

        driver.findElement(By.id("username"))
              .sendKeys("usuarioincorrecto");

        driver.findElement(By.id("password"))
              .sendKeys("99999");

        driver.findElement(By.id("loginBtn"))
              .click();

        String mensaje = driver
            .findElement(By.id("mensaje"))
            .getText();

        assertEquals(
            "Credenciales inválidas",
            mensaje
        );
    }
    @Test
    public void loginCamposVacios() {

        driver.findElement(By.id("loginBtn"))
              .click();

        String mensaje = driver
            .findElement(By.id("mensaje"))
            .getText();

        assertEquals(
            "Todos los campos son obligatorios",
            mensaje
        );
    }

}
