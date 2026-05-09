package com.nttdata.steps;

import com.nttdata.page.StorePage;
import org.openqa.selenium.WebDriver;

public class StoreSteps {
    private WebDriver driver;

    public StoreSteps(WebDriver driver) {
        this.driver = driver;
    }

    public void abrirTienda() {
        driver.get("https://qalab.bensg.com/store");
    }

    public void clickIniciarSesion() throws InterruptedException {
        driver.findElement(StorePage.btnIniciarSesion).click();
        Thread.sleep(2000);
    }

    public void clickCrearCuenta() throws InterruptedException {
        driver.findElement(StorePage.linkCrearCuenta).click();
        Thread.sleep(2000);
    }

    public void llenarFormulario() throws InterruptedException {
        driver.findElement(StorePage.tratamiento).click();
        driver.findElement(StorePage.nombre).sendKeys("Aarom Enrique");
        driver.findElement(StorePage.apellido).sendKeys("Alvarez Cruz");
        driver.findElement(StorePage.email).sendKeys("aaromrogelio053@gmail.com" + System.currentTimeMillis() + "gmail.com");
        driver.findElement(StorePage.password).sendKeys("auto123$$$!!");
        Thread.sleep(1000);
        driver.findElement(StorePage.checkboxPrivacidad).click();
        driver.findElement(StorePage.checkboxTerminos).click();
        Thread.sleep(1000);
    }

    public void clickGuardar() throws InterruptedException {
        driver.findElement(StorePage.btnGuardar).click();
        Thread.sleep(3000);
    }

    public String obtenerUsuarioLogeado() {
        return driver.findElement(StorePage.usuarioLogeado).getText();

    }

}
