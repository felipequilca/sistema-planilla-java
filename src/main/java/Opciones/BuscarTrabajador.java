package Opciones;

import Sistema.Trabajador;
import Sistema.UtilTabla;
import java.util.Scanner;

/**
 * Busca trabajadores por nombre y muestra sus datos horizontalmente.
 * Corresponde a la opción 6 del menú.
 */
public class BuscarTrabajador {

    public static void ejecutar(
            Scanner sc,
            Trabajador[] trabajadores,
            int contador) {

        if (contador == 0) {
            System.out.println("\nNo hay trabajadores registrados.");
            return;
        }

        System.out.print("\nIngrese el nombre del trabajador: ");
        String nombreBuscado = sc.nextLine();

        boolean encontrado = false;

        // Recorre el array y compara sin distinguir mayúsculas de minúsculas.
        for (int i = 0; i < contador; i++) {
            Trabajador t = trabajadores[i];

            if (t.getNombre().equalsIgnoreCase(nombreBuscado)) {

                // Matriz horizontal: encabezados en la primera fila
                // y los datos encontrados en la segunda.
                String[][] matrizResultado = new String[2][14];

                matrizResultado[0][0] = "CODIGO";
                matrizResultado[0][1] = "NOMBRE";
                matrizResultado[0][2] = "APELLIDO";
                matrizResultado[0][3] = "DNI";
                matrizResultado[0][4] = "EDAD";
                matrizResultado[0][5] = "BASE";
                matrizResultado[0][6] = "H. EXTRAS";
                matrizResultado[0][7] = "PAGO H.E.";
                matrizResultado[0][8] = "BRUTO";
                matrizResultado[0][9] = "AFP";
                matrizResultado[0][10] = "ESSALUD";
                matrizResultado[0][11] = "DESCUENTO";
                matrizResultado[0][12] = "NETO";
                matrizResultado[0][13] = "ANIOS";

                matrizResultado[1][0] = t.getCodigo();
                matrizResultado[1][1] = t.getNombre();
                matrizResultado[1][2] = t.getApellido();
                matrizResultado[1][3] = t.getDni();
                matrizResultado[1][4] = String.valueOf(t.getEdad());
                matrizResultado[1][5] = String.format("%.2f", t.getSueldoBase());
                matrizResultado[1][6] = String.valueOf(t.getHorasExtras());
                matrizResultado[1][7] = String.format("%.2f", t.getPagoHoraExtra());
                matrizResultado[1][8] = String.format("%.2f", t.calcularBruto());
                matrizResultado[1][9] = String.format("%.2f", t.calcularAFP());
                matrizResultado[1][10] = String.format("%.2f", t.calcularEssalud());
                matrizResultado[1][11] = String.format("%.2f", t.calcularDescuento());
                matrizResultado[1][12] = String.format("%.2f", t.calcularNeto());
                matrizResultado[1][13] = String.valueOf(t.getAniosTrabajo());

                int[] anchos = {14, 15, 15, 14, 10, 12, 12, 12, 12, 12, 12, 14, 12, 10};

                UtilTabla.imprimir(
                        "                                   TRABAJADOR ENCONTRADO",
                        matrizResultado,
                        anchos);

                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("\nTrabajador no encontrado.");
        }
    }
}
