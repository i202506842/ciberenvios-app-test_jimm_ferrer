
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

public class RastrearEnvioPorCodigo implements Task {

    private final String codigo;

    public RastrearEnvioPorCodigo(String codigo) {
        this.codigo = codigo;
    }

    public static RastrearEnvioPorCodigo conCodigo(String codigo) {
        return instrumented(RastrearEnvioPorCodigo.class, codigo);
    }

    @Override
    @Step("{0} rastrea el envío #codigo")
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                WaitUntil.the(EnviosPage.CODIGO_RASTREO, isVisible())
                        .forNoMoreThan(15).seconds(),

                Enter.theValue(codigo)
                        .into(EnviosPage.CODIGO_RASTREO),

                OcultarTeclado.siEstaVisible(),

                Click.on(EnviosPage.RASTREAR),

                WaitUntil.the(EnviosPage.ESTADO, isVisible())
                        .forNoMoreThan(20).seconds()
        );
    }
}
