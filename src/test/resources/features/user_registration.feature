#Autor: Andres Guzman
@stories


Feature: The user will register at Bon-Bonite

  As a bon bonite visiter
  I want to create an account
  To acces the store services

  @Register
  @Smoke
  @Regression
  Scenario: Register a new user
    Given The user is in account page
    When completes the form whit the data
      | ID              | NAME            | LASTNAME           | EMAIL           | PASSWORD          | CONFIRM_PASSWORD          |
      | CEDULA_REGISTRO | NOMBRES_REGISTRO | APELLIDOS_REGISTRO | CORREO_REGISTRO | PASSWORD_REGISTRO | CONFIRM_PASSWORD_REGISTRO |
    Then should see register succesful message
