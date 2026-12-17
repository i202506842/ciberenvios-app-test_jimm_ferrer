package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;

import pe.edu.cibertec.ciberenvios.screenplay.questions.Login;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Inicio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IniciarSesion;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class LoginStepDefinitions {

    @When("inicia sesión con usuario {string} y contraseña {string}")
    public void iniciaSesion(String usuario, String clave) {

        theActorInTheSpotlight().attemptsTo(
                IniciarSesion.conCredenciales(usuario, clave)
        );
    }

    @Then("debería ver el saludo {string}")
    public void deberiaVerElSaludo(String saludo) {

        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(InicioPage.BIENVENIDA, isVisible())
                        .forNoMoreThan(15).seconds(),

                Ensure.that(Inicio.bienvenida()).isEqualTo(saludo)
        );
    }

    @Then("debería ver el mensaje {string}")
    public void deberiaVerElMensaje(String mensaje) {

        Actor actor = theActorInTheSpotlight();

        Question<String> pregunta;
        net.serenitybdd.screenplay.targets.Target objetivo;

        switch (mensaje) {
            case "El usuario es obligatorio":
                pregunta = Login.errorUsuario();
                objetivo = LoginPage.ERROR_USUARIO;
                break;

            case "La contraseña es obligatoria":
                pregunta = Login.errorClave();
                objetivo = LoginPage.ERROR_CLAVE;
                break;

            case "Credenciales inválidas":
                pregunta = Login.errorLogin();
                objetivo = LoginPage.ERROR_LOGIN;
                break;

            default:
                throw new IllegalArgumentException(
                        "Mensaje no reconocido: " + mensaje
                );
        }

        actor.attemptsTo(
                WaitUntil.the(objetivo, isVisible())
                        .forNoMoreThan(10).seconds(),

                Ensure.that(pregunta).isEqualTo(mensaje)
        );
    }

    @Then("debería permanecer en el login")
    public void deberiaPermanecerEnLogin() {

        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(LoginPage.TITULO, isVisible())
                        .forNoMoreThan(10).seconds(),

                Ensure.that(Login.titulo())
                        .isEqualTo("Ingresa a tu cuenta")
        );
    }
}