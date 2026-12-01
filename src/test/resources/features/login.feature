#Autor: Andres Guzman
@stories

Feature: Login in Bon Bonite

  @Login
    @Regression
  Scenario Outline: Doing Login with different credentials

    Given The user is in the login Page
    When the user put his id "<Id>" and password "<Password>"
    Then should see the auth result message "<Message>"

    @Smoke
    Examples: Successful login
      | Id           | Password        | Message        |
      | CEDULA_VALIDA | PASSWORD_VALIDA | ACCESO_EXITOSO |

    Examples: Invalid credentials
      | Id                | Password          | Message                |
      | CEDULA_VALIDA     | PASSWORD_INVALIDA | CREDENCIALES_INVALIDAS |
      | CEDULA_INEXISTENTE | PASSWORD_VALIDA   | CREDENCIALES_INVALIDAS |