package com.nttdata.steps;

import com.nttdata.page.MercadoLibrePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class MercadoLibreSteps {

    private WebDriver driver;

    public MercadoLibreSteps(WebDriver driver) {
        this.driver = driver;
    }

    public void abrirMercadoLibre(){
        driver.get("https://www.mercadolibre.com.pe/");
    }

    public void buscarProducto(String producto) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(MercadoLibrePage.campoBusqueda));
        driver.findElement(MercadoLibrePage.campoBusqueda).sendKeys(producto);
        driver.findElement(MercadoLibrePage.btnBuscar).click();
        Thread.sleep(3000);
    }

    public int obtenerCantidadResultados(){
        List<WebElement> resultados =  driver.findElements(MercadoLibrePage.listaResultados);

        return resultados.size();
    }

    public String ObtenerPrimerTitulo() throws InterruptedException {
        Thread.sleep(3000);
        List<WebElement> titulos = driver.findElements(MercadoLibrePage.titulosResultados);
        String titulo = titulos.get(0).getText();
        System.out.println("El primer titulo encontrado es:" + titulo);
        return titulo;
    }
}
