package Opciones;

import Sistema.Trabajador;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Clase encargada de exportar la información del sistema a archivos HTML.
 *
 * Utiliza únicamente etiquetas HTML, sin CSS ni JavaScript. Cada método
 * privado genera un reporte diferente y Files.writeString() guarda el
 * contenido en archivos que pueden abrirse en un navegador.
 */
public class ExportarHTML {

    // Nombre de la carpeta donde se guardarán los archivos generados.
    private static final String CARPETA = "reportes_html";

    /**
     * Método principal de exportación. Verifica que existan registros,
     * crea la carpeta y llama a los cuatro métodos generadores.
     */
    public static void generarReportes(Trabajador[] trabajadores, int contador) {
        if (contador == 0) {
            System.out.println("\nNo hay trabajadores registrados para exportar.");
            return;
        }

        try {
            Path carpeta = Paths.get(CARPETA);
            Files.createDirectories(carpeta);
            generarTrabajadores(carpeta, trabajadores, contador);
            generarPlanilla(carpeta, trabajadores, contador);
            generarAntiguedad(carpeta, trabajadores, contador);
            generarReporteGeneral(carpeta, trabajadores, contador);
            System.out.println("\nReportes HTML generados en:");
            System.out.println(carpeta.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("Error al generar HTML: " + e.getMessage());
        }
    }

    /** Genera Trabajadores.html con código, nombre, apellido, DNI y edad. */
    private static void generarTrabajadores(Path carpeta, Trabajador[] trabajadores, int contador) throws IOException {
        StringBuilder filas = new StringBuilder();
        for (int i = 0; i < contador; i++) {
            Trabajador t = trabajadores[i];
            filas.append("<tr>")
                 .append(td(String.valueOf(i + 1)))
                 .append(td(t.getCodigo()))
                 .append(td(t.getNombre()))
                 .append(td(t.getApellido()))
                 .append(td(t.getDni()))
                 .append(td(String.valueOf(t.getEdad())))
                 .append("</tr>");
        }
        String contenido = "<h1>TRABAJADORES REGISTRADOS</h1><hr>"
                + "<table border='1' cellpadding='6' cellspacing='0'>"
                + "<tr><th>N°</th><th>Código</th><th>Nombre</th><th>Apellido</th><th>DNI</th><th>Edad</th></tr>"
                + filas + "</table>";
        escribir(carpeta.resolve("Trabajadores.html"), plantilla("Trabajadores", contenido));
    }

    /** Genera PlanillaGeneral.html con todos los cálculos salariales. */
    private static void generarPlanilla(Path carpeta, Trabajador[] trabajadores, int contador) throws IOException {
        StringBuilder filas = new StringBuilder();
        for (int i = 0; i < contador; i++) {
            Trabajador t = trabajadores[i];
            filas.append("<tr>")
                 .append(td(t.getCodigo())).append(td(t.getNombre())).append(td(t.getApellido())).append(td(t.getDni()))
                 .append(td(moneda(t.getSueldoBase()))).append(td(moneda(t.calcularExtras())))
                 .append(td(moneda(t.calcularBruto()))).append(td(moneda(t.calcularAFP())))
                 .append(td(moneda(t.calcularEssalud()))).append(td(moneda(t.calcularDescuento())))
                 .append(td(moneda(t.calcularNeto()))).append("</tr>");
        }
        String contenido = "<h1>PLANILLA GENERAL</h1><hr>"
                + "<table border='1' cellpadding='6' cellspacing='0'>"
                + "<tr><th>Código</th><th>Nombre</th><th>Apellido</th><th>DNI</th><th>Base</th><th>Extras</th><th>Bruto</th><th>AFP</th><th>Essalud</th><th>Descuento</th><th>Neto</th></tr>"
                + filas + "</table>";
        escribir(carpeta.resolve("PlanillaGeneral.html"), plantilla("Planilla general", contenido));
    }

    /** Genera Antiguedad.html y calcula promedio y mayor antigüedad. */
    private static void generarAntiguedad(Path carpeta, Trabajador[] trabajadores, int contador) throws IOException {
        StringBuilder filas = new StringBuilder();
        int suma = 0, mayor = -1;
        String antiguo = "";
        for (int i = 0; i < contador; i++) {
            Trabajador t = trabajadores[i];
            filas.append("<tr>")
                 .append(td(String.valueOf(i + 1))).append(td(t.getCodigo())).append(td(t.getNombre()))
                 .append(td(t.getApellido())).append(td(t.getDni())).append(td(String.valueOf(t.getAniosTrabajo())))
                 .append("</tr>");
            suma += t.getAniosTrabajo();
            if (t.getAniosTrabajo() > mayor) {
                mayor = t.getAniosTrabajo();
                antiguo = t.getNombre() + " " + t.getApellido();
            }
        }
        double promedio = (double) suma / contador;
        String contenido = "<h1>ANTIGÜEDAD EN LA EMPRESA</h1><hr>"
                + "<table border='1' cellpadding='6' cellspacing='0'>"
                + "<tr><th>N°</th><th>Código</th><th>Nombre</th><th>Apellido</th><th>DNI</th><th>Años</th></tr>"
                + filas + "</table><hr><h2>Resumen</h2><ul>"
                + "<li><b>Mayor antigüedad:</b> " + escapar(antiguo) + " (" + mayor + " años)</li>"
                + "<li><b>Promedio:</b> " + String.format("%.2f", promedio) + " años</li></ul>";
        escribir(carpeta.resolve("Antiguedad.html"), plantilla("Antigüedad", contenido));
    }

    /** Genera ReporteGeneral.html con detalle e indicadores generales. */
    private static void generarReporteGeneral(Path carpeta, Trabajador[] trabajadores, int contador) throws IOException {
        StringBuilder filas = new StringBuilder();
        double suma = 0, mayor = -1, menor = Double.MAX_VALUE;
        String nomMayor = "", nomMenor = "";

        for (int i = 0; i < contador; i++) {
            Trabajador t = trabajadores[i];
            double neto = t.calcularNeto();
            suma += neto;
            if (neto > mayor) { mayor = neto; nomMayor = t.getNombre() + " " + t.getApellido(); }
            if (neto < menor) { menor = neto; nomMenor = t.getNombre() + " " + t.getApellido(); }

            filas.append("<tr>")
                 .append(td(t.getCodigo())).append(td(t.getNombre())).append(td(t.getApellido())).append(td(t.getDni()))
                 .append(td(String.valueOf(t.getEdad()))).append(td(moneda(t.calcularBruto())))
                 .append(td(moneda(t.calcularAFP()))).append(td(moneda(t.calcularEssalud())))
                 .append(td(moneda(t.calcularDescuento()))).append(td(moneda(neto))).append("</tr>");
        }

        double promedio = suma / contador;
        String contenido = "<h1>REPORTE GENERAL</h1><hr><h2>Indicadores</h2><ul>"
                + "<li><b>Total:</b> " + contador + "</li>"
                + "<li><b>Promedio neto:</b> " + moneda(promedio) + "</li>"
                + "<li><b>Mayor sueldo:</b> " + moneda(mayor) + " - " + escapar(nomMayor) + "</li>"
                + "<li><b>Menor sueldo:</b> " + moneda(menor) + " - " + escapar(nomMenor) + "</li></ul><hr>"
                + "<table border='1' cellpadding='6' cellspacing='0'>"
                + "<tr><th>Código</th><th>Nombre</th><th>Apellido</th><th>DNI</th><th>Edad</th><th>Bruto</th><th>AFP</th><th>Essalud</th><th>Descuento</th><th>Neto</th></tr>"
                + filas + "</table>";
        escribir(carpeta.resolve("ReporteGeneral.html"), plantilla("Reporte general", contenido));
    }

    /**
     * Construye la estructura básica de un documento HTML puro.
     * Recibe el título y el contenido específico de cada reporte.
     */
    private static String plantilla(String titulo, String contenido) {
        return "<!DOCTYPE html><html lang='es'><head><meta charset='UTF-8'>"
                + "<meta name='viewport' content='width=device-width, initial-scale=1.0'>"
                + "<title>" + escapar(titulo) + "</title></head><body>"
                + contenido + "</body></html>";
    }

    /** Convierte un texto en una celda <td> de HTML. */
    private static String td(String valor) { return "<td>" + escapar(valor) + "</td>"; }
    /** Formatea un número como monto monetario con dos decimales. */
    private static String moneda(double valor) { return String.format("S/ %.2f", valor); }

    /**
     * Reemplaza caracteres especiales para que se muestren correctamente
     * dentro del documento HTML.
     */
    private static String escapar(String texto) {
        if (texto == null) return "";
        return texto.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;").replace("'", "&#39;");
    }

    /** Guarda el contenido generado usando codificación UTF-8. */
    private static void escribir(Path archivo, String contenido) throws IOException {
        Files.writeString(archivo, contenido, StandardCharsets.UTF_8);
    }
}
