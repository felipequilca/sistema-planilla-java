package Sistema;

/**
 * Clase que representa a cada trabajador registrado en el sistema.
 *
 * Aquí se almacenan sus datos personales y laborales. También se encuentran
 * los métodos que calculan horas extras, sueldo bruto, descuentos y sueldo
 * neto.
 */
public class Trabajador {

    // =============================
    // ATRIBUTOS PRIVADOS
    // =============================

    // Los atributos son private para aplicar encapsulamiento.
    private String nombre;
    private String apellido;
    private String dni;
    private int edad;
    private double sueldoBase;
    private int horasExtras;
    private double pagoHoraExtra;
    private int aniosTrabajo;

    /**
     * Constructor vacío.
     * Permite crear el objeto y asignar los datos después mediante setters.
     */
    public Trabajador() {
    }

    // =============================
    // GETTERS Y SETTERS
    // =============================

    // Los getters permiten obtener datos privados.
    public String getNombre() {
        return nombre;
    }

    // Los setters permiten asignar valores a los atributos privados.
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getSueldoBase() {
        return sueldoBase;
    }

    public void setSueldoBase(double sueldoBase) {
        this.sueldoBase = sueldoBase;
    }

    public int getHorasExtras() {
        return horasExtras;
    }

    public void setHorasExtras(int horasExtras) {
        this.horasExtras = horasExtras;
    }

    public double getPagoHoraExtra() {
        return pagoHoraExtra;
    }

    public void setPagoHoraExtra(double pagoHoraExtra) {
        this.pagoHoraExtra = pagoHoraExtra;
    }

    public int getAniosTrabajo() {
        return aniosTrabajo;
    }

    public void setAniosTrabajo(int aniosTrabajo) {
        this.aniosTrabajo = aniosTrabajo;
    }

    // =============================
    // GENERACIÓN DEL CÓDIGO
    // =============================

    /**
     * Genera un código de 4 letras y 2 números.
     *
     * - Primera letra del nombre en mayúscula.
     * - Segunda letra del nombre en minúscula.
     * - Primera letra del apellido en mayúscula.
     * - Segunda letra del apellido en minúscula.
     * - Dos números correspondientes a la edad.
     *
     * Ejemplo: Daniel Chavez, 20 años -> DaCh20.
     */
    public String getCodigo() {

        String nombreLimpio = nombre.trim();
        String apellidoLimpio = apellido.trim();

        // Obtiene hasta dos letras del nombre sin provocar error
        // cuando el texto tiene una sola letra.
        String parteNombre = nombreLimpio.length() >= 2
                ? nombreLimpio.substring(0, 2)
                : nombreLimpio;

        // Obtiene hasta dos letras del apellido.
        String parteApellido = apellidoLimpio.length() >= 2
                ? apellidoLimpio.substring(0, 2)
                : apellidoLimpio;

        // Convierte cada parte al formato: primera mayúscula y segunda minúscula.
        parteNombre = darFormato(parteNombre);
        parteApellido = darFormato(parteApellido);

        // %02d garantiza que la edad tenga al menos dos dígitos.
        String edadCodigo = String.format("%02d", edad);

        return parteNombre + parteApellido + edadCodigo;
    }

    /**
     * Convierte un texto corto al formato Mayúscula + minúscula.
     */
    private String darFormato(String texto) {

        if (texto.isEmpty()) {
            return "";
        }

        String primera = texto.substring(0, 1).toUpperCase();

        if (texto.length() == 1) {
            return primera;
        }

        String segunda = texto.substring(1, 2).toLowerCase();
        return primera + segunda;
    }

    // =============================
    // MÉTODOS DE CÁLCULO
    // =============================

    /** Calcula el pago total obtenido por horas extras. */
    public double calcularExtras() {
        return horasExtras * pagoHoraExtra;
    }

    /** Calcula el sueldo bruto: sueldo base más horas extras. */
    public double calcularBruto() {
        return sueldoBase + calcularExtras();
    }

    /** Calcula el 10 % del sueldo bruto correspondiente a AFP. */
    public double calcularAFP() {
        return calcularBruto() * 0.10;
    }

    /** Calcula el 9 % del sueldo bruto correspondiente a Essalud. */
    public double calcularEssalud() {
        return calcularBruto() * 0.09;
    }

    /** Suma AFP y Essalud para obtener el descuento total. */
    public double calcularDescuento() {
        return calcularAFP() + calcularEssalud();
    }

    /** Calcula el sueldo neto restando los descuentos al sueldo bruto. */
    public double calcularNeto() {
        return calcularBruto() - calcularDescuento();
    }
}
