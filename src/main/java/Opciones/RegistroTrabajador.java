package Opciones;

import Sistema.Trabajador;
import java.util.Scanner;

/**
 * Clase encargada de registrar trabajadores.
 * Corresponde a la opción 1 del menú principal.
 */
public class RegistroTrabajador {

    /**
     * Crea un objeto Trabajador, solicita sus datos y lo guarda en el array.
     * Devuelve el contador actualizado.
     */
    public static int ejecutar(
            Scanner sc,
            Trabajador[] trabajadores,
            int contador) {

        // Evita guardar más objetos que la capacidad del array.
        if (contador >= trabajadores.length) {
            System.out.println("\nMáximo de trabajadores alcanzado.");
            return contador;
        }

        // Crea un objeto nuevo y vacío.
        Trabajador nuevoTrabajador = new Trabajador();

        System.out.println("\n========================================");
        System.out.println("       REGISTRO DE TRABAJADOR");
        System.out.println("========================================");

        // Los setters guardan los datos en los atributos privados del objeto.
        System.out.print("Nombre: ");
        nuevoTrabajador.setNombre(sc.nextLine());

        System.out.print("Apellido: ");
        nuevoTrabajador.setApellido(sc.nextLine());

        // Valida que el DNI tenga exactamente 8 números.
        while (true) {
            System.out.print("DNI (8 numeros): ");
            String dni = sc.nextLine();

            if (dni.length() == 8 && dni.matches("\\d+")) {
                nuevoTrabajador.setDni(dni);
                break;
            }

            System.out.println("DNI invalido.");
        }

        System.out.print("Edad: ");
        nuevoTrabajador.setEdad(sc.nextInt());

        System.out.print("Sueldo base: ");
        nuevoTrabajador.setSueldoBase(sc.nextDouble());

        System.out.print("Horas extras: ");
        nuevoTrabajador.setHorasExtras(sc.nextInt());

        System.out.print("Pago por hora extra: ");
        nuevoTrabajador.setPagoHoraExtra(sc.nextDouble());

        System.out.print("Anios en la empresa: ");
        nuevoTrabajador.setAniosTrabajo(sc.nextInt());

        // Limpia el salto de línea pendiente del Scanner.
        sc.nextLine();

        // Guarda el objeto en la posición libre indicada por contador.
        trabajadores[contador] = nuevoTrabajador;
        contador++;

        System.out.println("\nTrabajador registrado correctamente.");
        System.out.println("Codigo generado: " + nuevoTrabajador.getCodigo());

        return contador;
    }
}
