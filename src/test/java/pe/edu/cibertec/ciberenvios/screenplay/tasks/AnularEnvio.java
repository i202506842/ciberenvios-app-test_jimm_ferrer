
package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import pe.edu.cibertec.ciberenvios.screenplay.ui.EnviosPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AnularEnvio implements Task {

    private final boolean confirmar;

    public AnularEnvio(boolean confirmar) {
        this.confirmar = confirmar;
    }

    public static AnularEnvio confirmando() {
        return instrumented(AnularEnvio.class, true);
    }

    public static AnularEnvio intentando() {
        return instrumented(AnularEnvio.class, false);
    }

    @Override
    @Step("{0} intenta anular el envío")
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                WaitUntil.the(EnviosPage.BTN_ANULAR, isVisible())
                        .forNoMoreThan(15).seconds(),

                Click.on(EnviosPage.BTN_ANULAR)
        );

        if (confirmar) {
            actor.attemptsTo(
                    WaitUntil.the(EnviosPage.ACEPTAR, isVisible())
                            .forNoMoreThan(10).seconds(),

                    Click.on(EnviosPage.ACEPTAR),

                    WaitUntil.the(EnviosPage.ESTADO, isVisible())
                            .forNoMoreThan(15).seconds()
            );
        } else {
            actor.attemptsTo(
                    WaitUntil.the(EnviosPage.ERROR_ANULAR, isVisible())
                            .forNoMoreThan(10).seconds()
            );
        }
    }
}
