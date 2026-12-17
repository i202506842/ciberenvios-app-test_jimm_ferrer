package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

public class Login {

    public static Question<String> titulo() {
        return Text.of(LoginPage.TITULO)
                .describedAs("el título del login");
    }

    public static Question<String> errorUsuario() {
        return Text.of(LoginPage.ERROR_USUARIO)
                .describedAs("el mensaje de usuario obligatorio");
    }

    public static Question<String> errorClave() {
        return Text.of(LoginPage.ERROR_CLAVE)
                .describedAs("el mensaje de contraseña obligatoria");
    }

    public static Question<String> errorLogin() {
        return Text.of(LoginPage.ERROR_LOGIN)
                .describedAs("el mensaje de credenciales inválidas");
    }
}