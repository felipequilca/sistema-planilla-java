package Opciones;

import Sistema.Trabajador;

/**
 * Genera el reporte general y sus indicadores.
 * Corresponde a la opción 5 del menú.
 */
public class ReporteGeneral {

    public static void ejecutar(
            Trabajador[] trabajadores,
            int contador) {

        if (contador == 0) {
            System.out.println("\nNo hay trabajadores registrados.");
            return;
        }

        String[][] matrizReporte = new String[contador + 1][10];

        matrizReporte[0][0] = "CÓDIGO";
        matrizReporte[0][1] = "NOMBRE";
        matrizReporte[0][2] = "APELLIDO";
        matrizReporte[0][3] = "DNI";
        matrizReporte[0][4] = "EDAD";
        matrizReporte[0][5] = "BRUTO";
        matrizReporte[0][6] = "AFP";
        matrizReporte[0][7] = "ESSALUD";
        matrizReporte[0][8] = "DESCUENTO";
        matrizReporte[0][9] = "NETO";

        double sumaNetos = 0;
        double mayor = -1;
        double menor = Double.MAX_VALUE;
        String nombreMayor = "";
        String nombreMenor = "";

        for (int i = 0; i < contador; i++) {
            Trabajador t = trabajadores[i];
            double neto = t.calcularNeto();

            // Acumula todos los sueldos netos.
            sumaNetos += neto;

            if (neto > mayor) {
                mayor = neto;
                nombreMayor = t.getNombre() + " " + t.getApellido();
            }

            if (neto < menor) {
                menor = neto;
                nombreMenor = t.getNombre() + " " + t.getApellido();
            }

            matrizReporte[i + 1][0] = t.getCodigo();
            matrizReporte[i + 1][1] = t.getNombre();
            matrizReporte[i + 1][2] = t.getApellido();
            matrizReporte[i + 1][3] = t.getDni();
            matrizReporte[i + 1][4] = String.valueOf(t.getEdad());
            matrizReporte[i + 1][5] = String.format("%.2f", t.calcularBruto());
            matrizReporte[i + 1][6] = String.format("%.2f", t.calcularAFP());
            matrizReporte[i + 1][7] = String.format("%.2f", t.calcularEssalud());
            matrizReporte[i + 1][8] = String.format("%.2f", t.calcularDescuento());
            matrizReporte[i + 1][9] = String.format("%.2f", neto);
        }

        int[] anchos = {14, 15, 15, 14, 10, 13, 12, 12, 15, 13};

        UtilTabla.imprimir(
                "                                  REPORTE GENERAL",
                matrizReporte,
                anchos);

        double promedio = sumaNetos / contador;

        String[][] estadisticas = {
            {"INDICADOR", "RESULTADO"},
            {"Total de trabajadores", String.valueOf(contador)},
            {"Promedio sueldo neto", String.format("%.2f", promedio)},
            {"Mayor sueldo neto", String.format("%.2f - %s", mayor, nombreMayor)},
            {"Menor sueldo neto", String.format("%.2f - %s", menor, nombreMenor)}
        };

        int[] anchosEstadisticas = {30, 45};

        UtilTabla.imprimir(
                "             INDICADORES GENERALES",
                estadisticas,
                anchosEstadisticas);
    }
}
