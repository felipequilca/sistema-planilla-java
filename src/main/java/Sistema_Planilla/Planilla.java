package Sistema_Planilla;

import Opciones.AntiguedadEmpresa;
import Opciones.BuscarTrabajador;
import Opciones.CierreSistema;
import Opciones.ConsultaTrabajadores;
import Opciones.ExportarHTML;
import Opciones.PlanillaGeneral;
import Opciones.RegistroTrabajador;
import Opciones.ReporteGeneral;
import Sistema.Trabajador;
import Sistema.UtilTabla;
import java.util.Scanner;

/**
 * Clase principal y punto de inicio del sistema.
 *
 * Controla la autenticación, crea el array de trabajadores, muestra el menú
 * y llama a la clase correspondiente según la opción elegida.
 */
public class Planilla {

    public static void main(String[] args) {

        // Scanner permite leer datos ingresados por teclado.
        Scanner sc = new Scanner(System.in);

        String correoRegistrado;
        String claveRegistrada;

        // =============================
        // REGISTRO DEL USUARIO
        // =============================

        System.out.println("========================================");
        System.out.println("          REGISTRO DE USUARIO");
        System.out.println("========================================");

        // Repite la solicitud hasta obtener un correo con @ y punto.
        while (true) {
            System.out.print("Correo electronico: ");
            correoRegistrado = sc.nextLine();

            if (correoRegistrado.contains("@")
                    && correoRegistrado.contains(".")) {
                break;
            }

            System.out.println("Correo inválido.");
        }

        // Valida que la contraseña sea un DNI de 8 números.
        while (true) {
            System.out.print("Contrasena (DNI de 8 digitos): ");
            claveRegistrada = sc.nextLine();

            if (claveRegistrada.length() == 8
                    && claveRegistrada.matches("\\d+")) {
                break;
            }

            System.out.println("El DNI debe tener exactamente 8 numeros.");
        }

        System.out.println("\nUsuario registrado correctamente.");

        // =============================
        // INICIO DE SESIÓN
        // =============================

        // Contador de intentos fallidos.
        int intentos = 0;

        // Permite un máximo de cinco intentos.
        while (intentos < 5) {
            System.out.println("\n========================================");
            System.out.println("                 LOGIN");
            System.out.println("========================================");

            System.out.print("Correo: ");
            String correo = sc.nextLine();

            System.out.print("Contrasena: ");
            String clave = sc.nextLine();

            // equals() compara el contenido de las cadenas.
            if (correo.equals(correoRegistrado)
                    && clave.equals(claveRegistrada)) {
                System.out.println("\nAcceso correcto.");
                break;
            }

            intentos++;
            System.out.println("\nDatos incorrectos.");
            System.out.println("Intentos restantes: " + (5 - intentos));
        }

        // Bloquea el acceso al consumir todos los intentos.
        if (intentos == 5) {
            String[][] matrizBloqueo = {
                {"ESTADO", "MENSAJE"},
                {"Bloqueado", "Se alcanzó el límite de intentos."}
            };

            int[] anchos = {20, 45};

            UtilTabla.imprimir(
                    "          ACCESO BLOQUEADO",
                    matrizBloqueo,
                    anchos);

            sc.close();
            return;
        }

        // =============================
        // ARRAY DE OBJETOS
        // =============================

        /*
         * Reserva espacio para tres objetos Trabajador.
         * Para aumentar la capacidad solo se cambia el número 100.
         */
        Trabajador[] trabajadores = new Trabajador[100];

        // Indica cuántas posiciones del array están ocupadas.
        int contador = 0;
        int opcion;

        // =============================
        // MENÚ PRINCIPAL
        // =============================

        // do-while garantiza que el menú se muestre al menos una vez.
        do {
            System.out.println("\n========================================");
            System.out.println("         SISTEMA DE PLANILLA");
            System.out.println("========================================");
            System.out.println("1. Registrar trabajador");
            System.out.println("2. Mostrar datos personales");
            System.out.println("3. Mostrar planilla");
            System.out.println("4. Antiguedad en la empresa");
            System.out.println("5. Reporte general");
            System.out.println("6. Buscar trabajador por nombre");
            System.out.println("7. Exportar reportes a HTML");
            System.out.println("8. Salir");
            System.out.println("----------------------------------------");

            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            /*
             * switch dirige la ejecución a la clase asociada con cada opción.
             * break evita que se ejecuten los casos siguientes.
             */
            switch (opcion) {
                case 1 -> // Devuelve el contador actualizado después del registro.
                    contador = RegistroTrabajador.ejecutar(
                            sc, trabajadores, contador);

                case 2 -> ConsultaTrabajadores.ejecutar(
                            trabajadores, contador);

                case 3 -> PlanillaGeneral.ejecutar(
                            trabajadores, contador);

                case 4 -> AntiguedadEmpresa.ejecutar(
                            trabajadores, contador);

                case 5 -> ReporteGeneral.ejecutar(
                            trabajadores, contador);

                case 6 -> BuscarTrabajador.ejecutar(
                            sc, trabajadores, contador);

                case 7 -> ExportarHTML.generarReportes(
                            trabajadores, contador);

                case 8 -> CierreSistema.ejecutar();

                default -> System.out.println("\nOpción inválida.");
            }

        } while (opcion != 8);

        // Libera el recurso Scanner al terminar.
        sc.close();
    }
}
