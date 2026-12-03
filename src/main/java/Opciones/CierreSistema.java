package Opciones;

import Sistema.UtilTabla;

/**
 * Clase encargada de mostrar el mensaje final del programa.
 * Corresponde a la opción 8 del menú.
 */
public class CierreSistema {

    public static void ejecutar() {

        // El mensaje también se organiza en una matriz bidimensional.
        String[][] matrizCierre = {
            {"ESTADO", "MENSAJE"},
            {"Finalizado", "Gracias por utilizar el sistema."}
        };

        int[] anchos = {20, 45};

        UtilTabla.imprimir(
                "           CIERRE DEL SISTEMA",
                matrizCierre,
                anchos);
    }
}
