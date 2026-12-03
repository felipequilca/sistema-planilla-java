package Opciones;

/**
 * Clase auxiliar encargada de imprimir matrices bidimensionales
 * en forma de tabla dentro de la consola.
 *
 * Se utiliza en las opciones 2, 3, 4, 5 y 7.
 */
public class UtilTabla {

    /**
     * Imprime una matriz de tipo String[][] como una tabla.
     *
     * @param titulo título que aparecerá encima de la tabla
     * @param matriz matriz bidimensional con encabezados y datos
     * @param anchos ancho asignado a cada columna
     */
    public static void imprimir(
            String titulo,
            String[][] matriz,
            int[] anchos) {

        // Variable que guardará el ancho total de la tabla.
        int longitudLinea = 0;

        // Recorre el array de anchos y suma cada valor.
        for (int ancho : anchos) {
            longitudLinea += ancho;
        }

        // Imprime una línea superior.
        imprimirLinea(longitudLinea);

        // Muestra el título de la tabla.
        System.out.println(titulo);

        // Imprime otra línea debajo del título.
        imprimirLinea(longitudLinea);

        // Recorre las filas de la matriz.
        for (int i = 0; i < matriz.length; i++) {

            // Recorre las columnas de cada fila.
            for (int j = 0; j < matriz[i].length; j++) {

                // Obtiene el dato ubicado en la fila i y columna j.
                String dato = matriz[i][j];

                // Evita mostrar la palabra null si una posición está vacía.
                if (dato == null) {
                    dato = "";
                }

                // Imprime el dato usando el ancho correspondiente a su columna.
                System.out.printf(
                        "%-" + anchos[j] + "s",
                        dato);
            }

            // Salto de línea al terminar una fila.
            System.out.println();

            // Después de la primera fila, imprime una línea separadora.
            // La primera fila normalmente contiene los encabezados.
            if (i == 0) {
                imprimirLinea(longitudLinea);
            }
        }

        // Línea final de la tabla.
        imprimirLinea(longitudLinea);
    }

    /**
     * Imprime una línea formada por guiones.
     *
     * @param cantidad cantidad de guiones que se mostrarán
     */
    private static void imprimirLinea(int cantidad) {

        // Repite el carácter "-" la cantidad indicada.
        for (int i = 0; i < cantidad; i++) {
            System.out.print("-");
        }

        // Salto de línea después de terminar la línea.
        System.out.println();
    }
}
