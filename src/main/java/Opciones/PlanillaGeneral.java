package Opciones;

import Sistema.Trabajador;
import Sistema.UtilTabla;

/**
 * Genera la planilla de todos los trabajadores.
 * Corresponde a la opción 3 del menú.
 */
public class PlanillaGeneral {

    public static void ejecutar(
            Trabajador[] trabajadores,
            int contador) {

        if (contador == 0) {
            System.out.println("\nNo hay trabajadores registrados.");
            return;
        }

        // Cada fila representa a un trabajador y cada columna un dato salarial.
        String[][] matrizPlanilla = new String[contador + 1][11];

        matrizPlanilla[0][0] = "CÓDIGO";
        matrizPlanilla[0][1] = "NOMBRE";
        matrizPlanilla[0][2] = "APELLIDO";
        matrizPlanilla[0][3] = "DNI";
        matrizPlanilla[0][4] = "BASE";
        matrizPlanilla[0][5] = "EXTRAS";
        matrizPlanilla[0][6] = "BRUTO";
        matrizPlanilla[0][7] = "AFP";
        matrizPlanilla[0][8] = "ESSALUD";
        matrizPlanilla[0][9] = "DESCUENTO";
        matrizPlanilla[0][10] = "NETO";

        for (int i = 0; i < contador; i++) {
            Trabajador t = trabajadores[i];

            // Los métodos calcular... centralizan las fórmulas en Trabajador.
            matrizPlanilla[i + 1][0] = t.getCodigo();
            matrizPlanilla[i + 1][1] = t.getNombre();
            matrizPlanilla[i + 1][2] = t.getApellido();
            matrizPlanilla[i + 1][3] = t.getDni();
            matrizPlanilla[i + 1][4] = String.format("%.2f", t.getSueldoBase());
            matrizPlanilla[i + 1][5] = String.format("%.2f", t.calcularExtras());
            matrizPlanilla[i + 1][6] = String.format("%.2f", t.calcularBruto());
            matrizPlanilla[i + 1][7] = String.format("%.2f", t.calcularAFP());
            matrizPlanilla[i + 1][8] = String.format("%.2f", t.calcularEssalud());
            matrizPlanilla[i + 1][9] = String.format("%.2f", t.calcularDescuento());
            matrizPlanilla[i + 1][10] = String.format("%.2f", t.calcularNeto());
        }

        int[] anchos = {14, 15, 15, 14, 12, 12, 12, 12, 12, 14, 12};

        UtilTabla.imprimir(
                "                                      PLANILLA GENERAL",
                matrizPlanilla,
                anchos);
    }
}
