
package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import pe.edu.cibertec.ciberenvios.screenplay.ui.EnviosPage;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RastrearEnvio implements Task {

    public static RastrearEnvio conCodigoRecordado() {
        return instrumented(RastrearEnvio.class);
    }

    @Override
    @Step("{0} rastrea el envío con el código recibido")
    public <T extends Actor> void performAs(T actor) {

        String codigo = actor.recall("codigoEnvio");

        if (codigo == null || codigo.isBlank()) {
            throw new IllegalStateException(
                    "No existe un código de envío guardado"
            );
        }

        actor.attemptsTo(
                WaitUntil.the(EnviosPage.IR_INICIO, isVisible())
                        .forNoMoreThan(15).seconds(),

                Click.on(EnviosPage.IR_INICIO),

                WaitUntil.the(EnviosPage.CODIGO_RASTREO, isVisible())
                        .forNoMoreThan(15).seconds(),

                Enter.theValue(codigo)
                        .into(EnviosPage.CODIGO_RASTREO),

                OcultarTeclado.siEstaVisible(),

                Click.on(EnviosPage.RASTREAR),

                WaitUntil.the(EnviosPage.ESTADO, isVisible())
                        .forNoMoreThan(20).seconds(),

                WaitUntil.the(EnviosPage.MAPA, isVisible())
                        .forNoMoreThan(30).seconds()
        );
    }
}
