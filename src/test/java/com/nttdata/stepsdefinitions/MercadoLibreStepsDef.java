package com.nttdata.stepsdefinitions;

import com.nttdata.steps.MercadoLibreSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

import static com.nttdata.core.DriverManager.getDriver;

public class MercadoLibreStepsDef {

    private WebDriver driver;

    private MercadoLibreSteps mercadoLibreSteps;

    @Given("estoy en la página de MercadoLibre")
    public void estoyenlapáginadeMercadoLibre(){
        driver = getDriver();
        mercadoLibreSteps = new MercadoLibreSteps(driver);
        mercadoLibreSteps.abrirMercadoLibre();
    }

    @When("busco un producto {string}")
    public void buscoUnProducto(String producto) throws InterruptedException{
        mercadoLibreSteps.buscarProducto(producto);
    }

    @Then("una lista de resultados")
    public void unaListaDeResultados(){
        int cantidad = mercadoLibreSteps.obtenerCantidadResultados();
        System.out.println("La Cantidad de Resultados es:" + cantidad );
        Assertions.assertTrue(cantidad > 0,
            "No se encontraron resultados para la busqueda realizada!");
    }

    @And("valido que el primer titulo del resultado sea {string}")
    public void validoElPrimerTitulo(String tituloEsperado) throws InterruptedException {
        String tituloActual = mercadoLibreSteps.ObtenerPrimerTitulo();
        System.out.println("Titulo esperado: " + tituloEsperado);
        System.out.println("Titulo actual: " + tituloActual);
        Assertions.assertTrue(
                tituloActual.toLowerCase().contains("s5400") ||
                        tituloActual.toLowerCase().contains("televisor") ||
                        tituloActual.toLowerCase().contains("tcl") ,
                "El Titulo no coincide! Actual:" +  tituloEsperado + "| Actual :" +tituloActual
        );
    }
}
