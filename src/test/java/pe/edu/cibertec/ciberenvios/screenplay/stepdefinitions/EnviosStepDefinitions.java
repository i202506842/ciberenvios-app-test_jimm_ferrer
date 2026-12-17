
package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RegistrarEnvio;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.actors.OnStage;

import pe.edu.cibertec.ciberenvios.screenplay.tasks.AbrirCiberEnvios;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IniciarSesion;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvio;

import pe.edu.cibertec.ciberenvios.screenplay.questions.Envio;
import pe.edu.cibertec.ciberenvios.screenplay.ui.EnviosPage;

import java.util.Map;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import pe.edu.cibertec.ciberenvios.screenplay.tasks.AnularEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvioPorCodigo;
public class EnviosStepDefinitions {

    @Given("que Ana ingresó a CiberEnvíos")
    public void anaIngresoACiberEnvios() {

        Actor ana = OnStage.theActorCalled("Ana");

        ana.attemptsTo(
                AbrirCiberEnvios.enElLogin(),
                IniciarSesion.conCredenciales(
                        "ana",
                        "Cibertec123"
                )
        );
    }

    @When("registra un envío con los siguientes datos")
    public void registraUnEnvio(DataTable tabla) {

        Map<String, String> datos =
                tabla.asMap(String.class, String.class);

        theActorInTheSpotlight().attemptsTo(
                RegistrarEnvio.conDatos(datos)
        );
    }

    @Then("debería recibir una constancia por {string}")
    public void deberiaRecibirConstancia(String monto) {

        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(EnviosPage.MONTO, isVisible())
                        .forNoMoreThan(15).seconds(),

                Ensure.that(Envio.montoConstancia())
                        .isEqualTo(monto)
        );
    }

    @When("rastrea el envío con el código recibido")
    public void rastreaEnvio() {

        theActorInTheSpotlight().attemptsTo(
                RastrearEnvio.conCodigoRecordado()
        );
    }

    @Then("el envío debería estar {string}")
    public void envioDeberiaEstar(String estado) {

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Envio.estado())
                        .isEqualTo(estado)
        );
    }

    @Then("el detalle debería mostrar el código de la constancia")
    public void detalleDeberiaMostrarCodigo() {

        Actor actor = theActorInTheSpotlight();

        String codigo = actor.recall("codigoEnvio");

        actor.attemptsTo(
                Ensure.that(Envio.codigoDetalle())
                        .isEqualTo(codigo)
        );
    }

    @Then("debería ver el mapa de la ruta")
    public void deberiaVerMapa() {

        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(EnviosPage.MAPA, isVisible())
                        .forNoMoreThan(30).seconds(),

                Ensure.that(EnviosPage.MAPA).isDisplayed()
        );
    }
    @When("rastrea el envío {string}")
    public void rastreaEnvioPorCodigo(String codigo) {
        theActorInTheSpotlight().attemptsTo(
                RastrearEnvioPorCodigo.conCodigo(codigo)
        );
    }

    @When("anula el envío")
    public void anulaElEnvio() {
        theActorInTheSpotlight().attemptsTo(
                AnularEnvio.confirmando()
        );
    }

    @When("intenta anularlo")
    public void intentaAnularlo() {
        theActorInTheSpotlight().attemptsTo(
                AnularEnvio.intentando()
        );
    }

    @Then("debería ver el mensaje de anulación {string}")
    public void verificaMensajeAnulacion(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(EnviosPage.ERROR_ANULAR, isVisible())
                        .forNoMoreThan(10).seconds(),
                Ensure.that(Envio.mensajeAnulacion())
                        .isEqualTo(mensaje)
        );
    }

    @Then("el envío debería conservar el estado {string}")
    public void verificaEstadoConservado(String estado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Envio.estado())
                        .isEqualTo(estado)
        );
    }
}
