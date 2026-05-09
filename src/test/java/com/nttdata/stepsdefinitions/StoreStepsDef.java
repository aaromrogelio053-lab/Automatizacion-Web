package com.nttdata.stepsdefinitions;

import com.nttdata.steps.StoreSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

import static com.nttdata.core.DriverManager.getDriver;

public class StoreStepsDef {
    public WebDriver driver;
    private StoreSteps storeSteps;

    @Given("estoy en la pagina de la tienda")
    public void estoyenlaPaginaDeLaTienda(){
        driver = getDriver();
        storeSteps = new StoreSteps(driver);
        storeSteps.abrirTienda();
    }

    @When("doy click en la opcion iniciar sesion")
    public void doyClickIniciarSesion() throws InterruptedException {
        storeSteps.clickIniciarSesion();
    }

    @And("doy click en el link text cree una cuenta aqui")
    public void doyClickCrearCuenta() throws InterruptedException {
        storeSteps.clickCrearCuenta();
    }


    @And("lleno los campos del formulario para el registro")
    public void llenoLosCampos() throws InterruptedException {
        storeSteps.llenarFormulario();
    }


    @And("doy click en el boton guardar")
    public void doyClickGuardar() throws InterruptedException {
        storeSteps.clickGuardar();
    }

    @Then("deberia vizualizar mi usuario en la pantalla")
    public void validoUsuarioLogeado(){
        String usuario = storeSteps.obtenerUsuarioLogeado();
        System.out.println("Usuario logeado" + usuario);
        Assertions.assertFalse(usuario.isEmpty(),
            "No se visualiza el usuario logueado");
    }


}
