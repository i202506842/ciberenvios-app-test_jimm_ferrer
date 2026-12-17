package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class EnviosPage {

    // Inicio
    public static final Target BTN_ENVIAR =
            Target.the("botón registrar envío")
                    .located(AppiumBy.id("btn_enviar"));

    // Registro paso 1: Paquete
    public static final Target DESTINO =
            Target.the("selector de destino")
                    .located(AppiumBy.id("spn_destino"));

    public static Target opcionDestino(String destino) {
        return Target.the("opción de destino " + destino)
                .located(AppiumBy.androidUIAutomator(
                        "new UiSelector().resourceId(" +
                                "\"edu.pe.cibertec.ciberenvios:id/lbl_spinner_opcion\")" +
                                ".text(\"" + destino + "\")"
                ));
    }
    public static final Target CUPON_APLICADO =
            Target.the("confirmación de cupón aplicado")
                    .located(AppiumBy.id("lbl_cupon_aplicado"));
    public static final Target PESO =
            Target.the("peso del paquete")
                    .located(AppiumBy.id("inp_peso"));

    public static final Target EXPRES =
            Target.the("servicio exprés")
                    .located(AppiumBy.id("opc_expres"));

    public static final Target CONTINUAR =
            Target.the("botón continuar")
                    .located(AppiumBy.id("btn_continuar"));

    // Registro paso 2: Destinatario
    public static final Target DESTINATARIO =
            Target.the("nombre del destinatario")
                    .located(AppiumBy.id("inp_destinatario"));

    public static final Target DNI =
            Target.the("DNI del destinatario")
                    .located(AppiumBy.id("inp_dni"));

    public static final Target CELULAR =
            Target.the("celular del destinatario")
                    .located(AppiumBy.id("inp_celular"));

    public static final Target DOMICILIO =
            Target.the("entrega a domicilio")
                    .located(AppiumBy.id("opc_domicilio"));

    public static final Target DIRECCION =
            Target.the("dirección de entrega")
                    .located(AppiumBy.id("inp_direccion"));

    // Registro paso 3: Pago
    public static final Target CUPON =
            Target.the("campo de cupón")
                    .located(AppiumBy.id("inp_cupon"));

    public static final Target APLICAR_CUPON =
            Target.the("botón aplicar cupón")
                    .located(AppiumBy.id("btn_aplicar"));

    public static final Target YAPE =
            Target.the("método de pago Yape")
                    .located(AppiumBy.id("opc_yape"));

    // El importe del botón cambia dinámicamente
    public static final Target PAGAR =
            Target.the("botón pagar")
                    .located(AppiumBy.androidUIAutomator(
                            "new UiSelector().textStartsWith(\"Pagar S/\")"
                    ));

    public static final Target ACEPTAR =
            Target.the("aceptar confirmación de pago")
                    .located(AppiumBy.id("android:id/button1"));

    // Constancia
    public static final Target CODIGO =
            Target.the("código de constancia")
                    .located(AppiumBy.id("lbl_codigo"));

    public static final Target MONTO =
            Target.the("monto de constancia")
                    .located(AppiumBy.id("lbl_monto"));

    public static final Target IR_INICIO =
            Target.the("volver a inicio")
                    .located(AppiumBy.id("btn_ir_inicio"));

    // Rastreo
    public static final Target CODIGO_RASTREO =
            Target.the("campo código de rastreo")
                    .located(AppiumBy.id("inp_codigo"));

    public static final Target RASTREAR =
            Target.the("botón rastrear")
                    .located(AppiumBy.id("btn_rastrear"));

    // Detalle del envío
    public static final Target ESTADO =
            Target.the("estado del envío")
                    .located(AppiumBy.id("lbl_estado"));

    public static final Target CODIGO_DETALLE =
            Target.the("código en el detalle")
                    .located(AppiumBy.id("lbl_codigo"));

    public static final Target MAPA =
            Target.the("mapa de la ruta")
                    .located(AppiumBy.id("bloque_mapa"));
    public static final Target BTN_ANULAR =
            Target.the("botón anular envío")
                    .located(AppiumBy.id("btn_anular"));

    public static final Target ERROR_ANULAR =
            Target.the("mensaje de error de anulación")
                    .located(AppiumBy.id("err_anular"));
}