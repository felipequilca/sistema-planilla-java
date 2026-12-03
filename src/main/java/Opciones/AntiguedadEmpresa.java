package Opciones;

import Sistema.Trabajador;

/**
 * Analiza los años trabajados de cada empleado.
 * Corresponde a la opción 4 del menú.
 */
public class AntiguedadEmpresa {

    public static void ejecutar(
            Trabajador[] trabajadores,
            int contador) {

        if (contador == 0) {
            System.out.println("\nNo hay trabajadores registrados.");
            return;
        }

        String[][] matrizAntiguedad = new String[contador + 1][6];

        matrizAntiguedad[0][0] = "N°";
        matrizAntiguedad[0][1] = "CODIGO";
        matrizAntiguedad[0][2] = "NOMBRE";
        matrizAntiguedad[0][3] = "APELLIDO";
        matrizAntiguedad[0][4] = "DNI";
        matrizAntiguedad[0][5] = "ANIOS";

        // Acumulador usado para calcular el promedio.
        int sumaAnios = 0;
        int mayorAntiguedad = -1;
        String trabajadorAntiguo = "";

        for (int i = 0; i < contador; i++) {
            Trabajador t = trabajadores[i];

            matrizAntiguedad[i + 1][0] = String.valueOf(i + 1);
            matrizAntiguedad[i + 1][1] = t.getCodigo();
            matrizAntiguedad[i + 1][2] = t.getNombre();
            matrizAntiguedad[i + 1][3] = t.getApellido();
            matrizAntiguedad[i + 1][4] = t.getDni();
            matrizAntiguedad[i + 1][5] = String.valueOf(t.getAniosTrabajo());

            sumaAnios += t.getAniosTrabajo();

            // El if conserva al trabajador con el valor más alto encontrado.
            if (t.getAniosTrabajo() > mayorAntiguedad) {
                mayorAntiguedad = t.getAniosTrabajo();
                trabajadorAntiguo = t.getNombre() + " " + t.getApellido();
            }
        }

        int[] anchos = {6, 14, 18, 18, 14, 12};

        UtilTabla.imprimir(
                "                   ANTIGUEDAD EN LA EMPRESA",
                matrizAntiguedad,
                anchos);

        double promedio = (double) sumaAnios / contador;

        String[][] resumen = {
            {"INDICADOR", "RESULTADO"},
            {"Mayor antiguedad", trabajadorAntiguo + " (" + mayorAntiguedad + " anios)"},
            {"Promedio", String.format("%.2f anios", promedio)}
        };

        int[] anchosResumen = {25, 45};

        UtilTabla.imprimir(
                "             RESUMEN DE ANTIGUEDAD",
                resumen,
                anchosResumen);
    }
}
