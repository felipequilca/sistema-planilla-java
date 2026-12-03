package Opciones;

import Sistema.Trabajador;
import Sistema.UtilTabla;

/**
 * Muestra los datos personales de todos los trabajadores.
 * Corresponde a la opción 2 del menú.
 */
public class ConsultaTrabajadores {

    public static void ejecutar(
            Trabajador[] trabajadores,
            int contador) {

        if (contador == 0) {
            System.out.println("\nNo hay trabajadores registrados.");
            return;
        }

        // La primera fila contiene los encabezados y las demás los registros.
        String[][] matrizDatos = new String[contador + 1][6];

        matrizDatos[0][0] = "N°";
        matrizDatos[0][1] = "CODIGO";
        matrizDatos[0][2] = "NOMBRE";
        matrizDatos[0][3] = "APELLIDO";
        matrizDatos[0][4] = "DNI";
        matrizDatos[0][5] = "EDAD";

        // El for recorre los objetos guardados en el array.
        for (int i = 0; i < contador; i++) {
            matrizDatos[i + 1][0] = String.valueOf(i + 1);
            matrizDatos[i + 1][1] = trabajadores[i].getCodigo();
            matrizDatos[i + 1][2] = trabajadores[i].getNombre();
            matrizDatos[i + 1][3] = trabajadores[i].getApellido();
            matrizDatos[i + 1][4] = trabajadores[i].getDni();
            matrizDatos[i + 1][5] = String.valueOf(trabajadores[i].getEdad());
        }

        int[] anchos = {6, 14, 18, 18, 14, 10};

        // UtilTabla recorre e imprime automáticamente toda la matriz.
        UtilTabla.imprimir(
                "                     DATOS PERSONALES",
                matrizDatos,
                anchos);
    }
}
