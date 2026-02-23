package com.cristian.automation.stepdefinitions;

import com.cristian.automation.userinterfaces.Bancolombia;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.openqa.selenium.WebDriver;

import static net.serenitybdd.core.Serenity.getWebdriverManager;

public class UISmokeBancolombiaSteps {

    @Before
    public void setStage() {

        OnStage.setTheStage(new OnlineCast());
    }

    @Given("abro la pagina de Bancolombia")
    public void abroLaPaginaDeBancolombia() {

        OnStage.theActorCalled("Cris").attemptsTo(
                Open.url("https://www.bancolombia.com/personas")
        );
    }

    @When("el usuario da clic en corporativos")
    public void elUsuarioDaClicEnCorporativos() {
        // El actor en el foco realiza el clic en Corporativos
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(Bancolombia.BOTON_CORPORATIVOS)
        );
    }

    @And("el usuario da clic en capital inteligente")
    public void elUsuarioDaClicEnCapitalInteligente() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(Bancolombia.LINK_CAPITAL_INTELIGENTE)
        );
    }

    @When("el usuario selecciona la perspectiva de inversion")
    public void seleccionarPerspectiva() {
        WebDriver driver = getWebdriverManager().getWebdriver();


        for (String winHandle : driver.getWindowHandles()) {
            driver.switchTo().window(winHandle);
        }
        driver.manage().window().maximize();

        OnStage.theActorInTheSpotlight().attemptsTo(
                net.serenitybdd.screenplay.actions.Scroll.to(Bancolombia.LINK_PERSPECTIVA_2026),
                Click.on(Bancolombia.LINK_PERSPECTIVA_2026)
        );
    }

    @And("el usuario descarga el pdf")
    public void descargarPdf() {
        org.openqa.selenium.WebDriver driver = net.serenitybdd.core.Serenity.getWebdriverManager().getWebdriver();

        net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight().attemptsTo(
                net.serenitybdd.screenplay.waits.WaitUntil.the(Bancolombia.BOTON_DESCARGA_PDF,
                                net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent())
                        .forNoMoreThan(15).seconds(),
                net.serenitybdd.screenplay.actions.Scroll.to(Bancolombia.BOTON_DESCARGA_PDF)
        );

        org.openqa.selenium.WebElement element = driver.findElement(org.openqa.selenium.By.xpath("(//a[normalize-space()='Descarga informe'])[1]"));
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", element);

        try { Thread.sleep(3000); } catch (InterruptedException e) { e.printStackTrace(); }
    }

    @Then("el usuario valida que el pdf sea cargado correctamente")
    public void validarPdfCargado() {
        org.openqa.selenium.WebDriver driver = net.serenitybdd.core.Serenity.getWebdriverManager().getWebdriver();

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        String urlActual = driver.getCurrentUrl();
        System.out.println("URL detectada: " + urlActual);

        boolean esPdf = urlActual.toLowerCase().contains("efaidnbmnnnibpcajpcglclefindmkaj") ||
                urlActual.toLowerCase().contains("informe-perspectivas-inversion-2026.pdf");

        if (!esPdf) {
            throw new AssertionError("El documento no cargó correctamente. URL actual: " + urlActual);
        }
    }
}