package com.cristian.automation.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class Bancolombia {

    public static final Target BOTON_CORPORATIVOS = Target.the("botón Corporativos")
            .located(By.xpath("(//a[@id='header-empresas'])[1]"));

    public static final Target LINK_CAPITAL_INTELIGENTE = Target.the("Link de Capital Inteligente")
            .locatedBy("(//a[@class='header-menu_link'][contains(text(),'Capital')])[1]");

    public static final Target LINK_PERSPECTIVA_2026 = Target.the("Imagen Indicadores Perspectivas")
            .locatedBy("(//img[@alt='Indicadores'])[3]");

    public static final net.serenitybdd.screenplay.targets.Target BOTON_DESCARGA_PDF =
            net.serenitybdd.screenplay.targets.Target.the("Botón Descarga Informe PDF")
                    .locatedBy("(//a[normalize-space()='Descarga informe'])[1]");
}