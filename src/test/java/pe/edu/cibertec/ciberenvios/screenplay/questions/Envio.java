
package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import pe.edu.cibertec.ciberenvios.screenplay.ui.EnviosPage;

public class Envio {

    public static Question<String> montoConstancia() {
        return Text.of(EnviosPage.MONTO)
                .describedAs("el monto de la constancia");
    }

    public static Question<String> estado() {
        return Text.of(EnviosPage.ESTADO)
                .describedAs("el estado del envío");
    }

    public static Question<String> codigoDetalle() {
        return Text.of(EnviosPage.CODIGO_DETALLE)
                .describedAs("el código del envío");
    }
    public static Question<String> mensajeAnulacion() {
        return Text.of(EnviosPage.ERROR_ANULAR)
                .describedAs("mensaje de anulación");
    }
}
