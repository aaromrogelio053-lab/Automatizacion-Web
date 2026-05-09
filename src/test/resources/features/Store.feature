Feature: : Product Store
  @loginStore
  Scenario: Realizar el login Store
    Given estoy en la pagina de la tienda
    When doy click en la opcion iniciar sesion
    And doy click en el link text cree una cuenta aqui
    And lleno los campos del formulario para el registro
    And doy click en el boton guardar
    Then deberia vizualizar mi usuario en la pantalla
