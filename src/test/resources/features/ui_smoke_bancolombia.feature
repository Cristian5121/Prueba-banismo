Feature: UI Smoke Bancolombia

  Scenario: Abrir la home de Bancolombia
    Given abro la pagina de Bancolombia
    When el usuario da clic en corporativos
    And el usuario da clic en capital inteligente
    And el usuario selecciona la perspectiva de inversion
    And el usuario descarga el pdf
    Then el usuario valida que el pdf sea cargado correctamente

