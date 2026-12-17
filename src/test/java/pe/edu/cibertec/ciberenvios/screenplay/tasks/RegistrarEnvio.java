
package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;

import pe.edu.cibertec.ciberenvios.screenplay.ui.EnviosPage;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;

import java.util.Map;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistrarEnvio implements Task {

    private final Map<String, String> datos;

    public RegistrarEnvio(Map<String, String> datos) {
        this.datos = datos;
    }

    public static RegistrarEnvio conDatos(Map<String, String> datos) {
        return instrumented(RegistrarEnvio.class, datos);
    }

    @Override
    @Step("{0} registra un envío")
    public <T extends Actor> void performAs(T actor) {

        // PASO 1: PAQUETE
        actor.attemptsTo(
                WaitUntil.the(EnviosPage.BTN_ENVIAR, isVisible())
                        .forNoMoreThan(15).seconds(),

                Click.on(EnviosPage.BTN_ENVIAR),

                WaitUntil.the(EnviosPage.DESTINO, isVisible())
                        .forNoMoreThan(15).seconds(),

                Click.on(EnviosPage.DESTINO),

                Click.on(EnviosPage.opcionDestino(datos.get("destino"))),

                Enter.theValue(datos.get("peso"))
                        .into(EnviosPage.PESO),

                OcultarTeclado.siEstaVisible(),

                Click.on(EnviosPage.EXPRES),

                Click.on(EnviosPage.CONTINUAR)
        );

        // PASO 2: DESTINATARIO
        actor.attemptsTo(
                WaitUntil.the(EnviosPage.DESTINATARIO, isVisible())
                        .forNoMoreThan(15).seconds(),

                Enter.theValue(datos.get("destinatario"))
                        .into(EnviosPage.DESTINATARIO),

                Enter.theValue(datos.get("dni"))
                        .into(EnviosPage.DNI),

                Enter.theValue(datos.get("celular"))
                        .into(EnviosPage.CELULAR),

                OcultarTeclado.siEstaVisible(),

                Click.on(EnviosPage.DOMICILIO),

                WaitUntil.the(EnviosPage.DIRECCION, isVisible())
                        .forNoMoreThan(10).seconds(),

                Enter.theValue(datos.get("direccion"))
                        .into(EnviosPage.DIRECCION),

                OcultarTeclado.siEstaVisible(),

                Click.on(EnviosPage.CONTINUAR)
        );

        // PASO 3: PAGO
        actor.attemptsTo(
                WaitUntil.the(EnviosPage.CUPON, isVisible())
                        .forNoMoreThan(15).seconds(),

                Enter.theValue(datos.get("cupon"))
                        .into(EnviosPage.CUPON),

                OcultarTeclado.siEstaVisible(),

                Click.on(EnviosPage.APLICAR_CUPON),

                WaitUntil.the(EnviosPage.CUPON_APLICADO, isVisible())
                        .forNoMoreThan(10).seconds(),

                Click.on(EnviosPage.YAPE),

                Click.on(EnviosPage.PAGAR),

                WaitUntil.the(EnviosPage.ACEPTAR, isVisible())
                        .forNoMoreThan(10).seconds(),

                Click.on(EnviosPage.ACEPTAR),

                WaitUntil.the(EnviosPage.CODIGO, isVisible())
                        .forNoMoreThan(20).seconds()
        );

        // GUARDAR CÓDIGO DE CONSTANCIA
        String codigo = Text.of(EnviosPage.CODIGO)
                .answeredBy(actor)
                .trim();

        if (codigo.isEmpty()) {
            throw new AssertionError(
                    "No se encontró el código de constancia"
            );
        }

        actor.remember("codigoEnvio", codigo);
    }
}
