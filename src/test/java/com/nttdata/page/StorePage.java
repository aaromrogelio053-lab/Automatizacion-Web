package com.nttdata.page;

import org.openqa.selenium.By;

public class StorePage {

    public static By btnIniciarSesion = By.cssSelector(".user-info a");
    public static By linkCrearCuenta = By.cssSelector(".no-account a");
    public static By tratamiento = By.id("field-id_gender-1");
    public static By nombre = By.id("field-firstname");
    public static By apellido = By.id("field-lastname");
    public static By email = By.id("field-email");
    public static By password = By.id("field-password");
    public static By checkboxPrivacidad = By.cssSelector("[name='psgdpr']");
    public static By checkboxTerminos = By.cssSelector("[name='customer_privacy']");
    public static By btnGuardar = By.cssSelector("button.btn.btn-primary.form-control-submit");
    public static By usuarioLogeado = By.cssSelector(".account span");
}
