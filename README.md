# 💼 Sistema de Gestión de Planillas en Java

Aplicación de **consola** desarrollada en **Java** que permite registrar trabajadores, calcular sus remuneraciones, consultar información, buscar trabajadores por nombre y exportar reportes a **HTML puro**.

Proyecto académico de **Ingeniería de Sistemas**, desarrollado con **Apache NetBeans** aplicando programación estructurada y **Programación Orientada a Objetos (POO)**.

![Java](https://img.shields.io/badge/Java-Consola-orange)
![POO](https://img.shields.io/badge/Paradigma-POO-blue)
![NetBeans](https://img.shields.io/badge/IDE-Apache%20NetBeans-1B6AC6)
![Reportes](https://img.shields.io/badge/Reportes-HTML%20puro-lightgrey)

---

## 📑 Tabla de contenido

1. [Descripción general](#-descripción-general)
2. [Objetivo del proyecto](#-objetivo-del-proyecto)
3. [Características principales](#-características-principales)
4. [Tecnologías utilizadas](#-tecnologías-utilizadas)
5. [Conceptos de programación aplicados](#-conceptos-de-programación-aplicados)
6. [Estructura del proyecto](#-estructura-del-proyecto)
7. [Descripción de las clases](#-descripción-de-las-clases)
8. [Módulos del sistema](#-módulos-del-sistema)
9. [Cálculos de planilla](#-cálculos-de-planilla)
10. [Ejemplos de funcionamiento](#-ejemplos-de-funcionamiento)
11. [Instalación y ejecución](#-instalación-y-ejecución)
12. [Generación de reportes HTML](#-generación-de-reportes-html)
13. [Limitaciones actuales](#-limitaciones-actuales)
14. [Posibles mejoras futuras](#-posibles-mejoras-futuras)

---

## 📌 Descripción general

El sistema funciona íntegramente por consola. Al iniciar, solicita registrar un usuario (correo y contraseña) y luego iniciar sesión. Una vez autenticado, se muestra un menú con ocho opciones para gestionar la información de los trabajadores.

Los trabajadores se almacenan en memoria mediante un **arreglo de objetos** `Trabajador[]`. Toda la información tabular se presenta con una clase auxiliar que imprime **matrices bidimensionales** (`String[][]`), y los reportes se pueden exportar como archivos `.html` generados desde Java.

> ℹ️ El sistema **no usa base de datos, frameworks ni librerías externas**. Los datos viven únicamente mientras el programa está en ejecución.

## 🎯 Objetivo del proyecto

Demostrar la aplicación práctica de los siguientes conocimientos:

- Fundamentos de Java y estructuras de control.
- Programación Orientada a Objetos y encapsulamiento.
- Modularización y separación de responsabilidades en clases.
- Manejo de arreglos y matrices bidimensionales.
- Validación de datos de entrada.
- Operaciones matemáticas aplicadas a una planilla.
- Manejo de archivos y generación de reportes HTML.

## ✨ Características principales

| Módulo | Descripción |
|---|---|
| 🔐 Autenticación | Registro de usuario e inicio de sesión con máximo de **5 intentos**. |
| 👷 Registro de trabajadores | Datos personales y laborales, DNI validado y **código generado automáticamente**. |
| 📋 Datos personales | Listado de los trabajadores registrados. |
| 💰 Planilla general | Sueldo base, extras, bruto, AFP, EsSalud, descuento total y neto. |
| 🕓 Antigüedad | Años en la empresa por trabajador, mayor antigüedad y promedio. |
| 📊 Reporte general | Detalle de remuneraciones e indicadores (total, promedio, mayor y menor sueldo neto). |
| 🔎 Búsqueda por nombre | Búsqueda sin distinguir mayúsculas/minúsculas con resultado en tabla horizontal. |
| 🌐 Exportación a HTML | Genera 4 reportes en la carpeta `reportes_html`. |
| 🚪 Salir | Finaliza la ejecución del programa. |

## 🛠️ Tecnologías utilizadas

| Tecnología | Uso en el proyecto |
|---|---|
| **Java** | Lenguaje de programación (aplicación de consola). |
| **Apache NetBeans** | Entorno de desarrollo (proyecto Maven con `pom.xml`). |
| **HTML puro** | Formato de los reportes exportados (sin CSS ni JavaScript). |
| `java.util.Scanner` | Lectura de datos por teclado. |
| `java.nio.file` | Creación de carpetas y escritura de archivos (`Files`, `Path`, `Paths`). |

## 🧠 Conceptos de programación aplicados

- **POO:** clases y objetos, constructor, atributos `private`, getters y setters, métodos propios.
- **Encapsulamiento:** los datos de `Trabajador` solo se acceden mediante getters y setters.
- **Modularización:** cada opción del menú se implementa en su propia clase.
- **Arreglo de objetos:** `Trabajador[] trabajadores = new Trabajador[100];`
- **Matrices bidimensionales:** `String[][]` para armar las tablas que se imprimen en consola.
- **Estructuras de control:** `do-while`, `while`, `for`, `if`, `switch` con flechas (`->`).
- **Validación de datos:** longitud y formato con `length()` y `matches()`.
- **Manejo de archivos y excepciones:** `try-catch` con `IOException` al exportar HTML.

### Métodos y recursos de Java utilizados en el código

| Recurso | Dónde y para qué se usa |
|---|---|
| `substring()` | `Trabajador`: extrae letras para generar el código. |
| `equalsIgnoreCase()` | `BuscarTrabajador`: compara nombres sin distinguir mayúsculas. |
| `length()` | `Planilla`, `RegistroTrabajador`, `Trabajador`: validación de longitud. |
| `matches("\\d+")` | `Planilla` y `RegistroTrabajador`: valida que el texto sean solo dígitos. |
| `contains()` | `Planilla`: validación básica del correo (`@` y `.`). |
| `String.format()` / `printf()` | Formato de decimales (`%.2f`), código de edad (`%02d`) y columnas de tabla. |
| `StringBuilder` | `ExportarHTML`: construcción de las filas de las tablas HTML. |
| `Files.writeString()` | `ExportarHTML`: escritura de los archivos `.html`. |
| `Paths.get()` | `ExportarHTML`: ruta de la carpeta de reportes. |
| `Files.createDirectories()` | `ExportarHTML`: crea la carpeta `reportes_html` si no existe. |
| `StandardCharsets.UTF_8` | `ExportarHTML`: codificación de los archivos generados. |
| `try-catch` | `ExportarHTML`: captura `IOException`. |

## 📁 Estructura del proyecto

```text
SistemaPlanilla/
├── pom.xml
├── reportes_html/                  # Ejemplos de reportes generados (opción 7)
│   ├── Trabajadores.html
│   ├── PlanillaGeneral.html
│   ├── Antiguedad.html
│   └── ReporteGeneral.html
└── src/
    └── main/
        └── java/
            ├── Sistema_Planilla/
            │   └── Planilla.java           # Clase principal (main)
            ├── Clases/                     # Declaradas con `package Sistema;`
            │   ├── Trabajador.java
            │   └── UtilTabla.java
            └── Opciones/
                ├── RegistroTrabajador.java
                ├── ConsultaTrabajadores.java
                ├── PlanillaGeneral.java
                ├── AntiguedadEmpresa.java
                ├── ReporteGeneral.java
                ├── BuscarTrabajador.java
                ├── ExportarHTML.java
                ├── CierreSistema.java
                └── UtilTabla.java          # Copia de UtilTabla (package Opciones)
```

> ⚠️ **Observaciones sobre la estructura:**
> - La carpeta `Clases/` contiene archivos declarados con `package Sistema;`, por lo que en el código se importan como `Sistema.Trabajador` y `Sistema.UtilTabla`.
> - Existen **dos copias de `UtilTabla`** con el mismo contenido: `Sistema.UtilTabla` (la usan `Planilla`, `ConsultaTrabajadores`, `PlanillaGeneral`, `BuscarTrabajador` y `CierreSistema`) y `Opciones.UtilTabla` (la usan `AntiguedadEmpresa` y `ReporteGeneral`, sin necesidad de `import` por estar en el mismo paquete).

## 🧩 Descripción de las clases

| Clase | Paquete | Responsabilidad |
|---|---|---|
| `Planilla` | `Sistema_Planilla` | Clase principal. Registra al usuario, controla el login, crea el arreglo de trabajadores, muestra el menú y deriva cada opción a su clase. |
| `Trabajador` | `Sistema` | Entidad principal. Guarda los datos del trabajador, genera su código y contiene los métodos de cálculo de la planilla. |
| `UtilTabla` | `Sistema` / `Opciones` | Imprime en consola una matriz `String[][]` como tabla (título, líneas separadoras y columnas con ancho fijo). |
| `RegistroTrabajador` | `Opciones` | Solicita los datos, valida el DNI, guarda el objeto en el arreglo y devuelve el contador actualizado. |
| `ConsultaTrabajadores` | `Opciones` | Muestra la tabla de datos personales (N°, código, nombre, apellido, DNI, edad). |
| `PlanillaGeneral` | `Opciones` | Muestra la tabla de planilla con todos los cálculos salariales. |
| `AntiguedadEmpresa` | `Opciones` | Muestra los años de cada trabajador, la mayor antigüedad y el promedio. |
| `ReporteGeneral` | `Opciones` | Muestra el reporte consolidado e indicadores sobre el sueldo neto. |
| `BuscarTrabajador` | `Opciones` | Busca por nombre y muestra el resultado en una tabla horizontal. |
| `ExportarHTML` | `Opciones` | Genera los cuatro reportes `.html` dentro de la carpeta `reportes_html`. |
| `CierreSistema` | `Opciones` | Muestra el mensaje de cierre del sistema. |

## 🧭 Módulos del sistema

### 🔐 Autenticación (en `Planilla.java`)

1. **Registro de usuario:**
   - El **correo** se acepta si contiene `@` y `.` (validación básica con `contains()`).
   - La **contraseña** es un **DNI de exactamente 8 dígitos**: se valida con `length() == 8` y `matches("\\d+")`.
2. **Inicio de sesión:** compara correo y contraseña con `equals()`. Se permiten **5 intentos**; al agotarlos se muestra la tabla *ACCESO BLOQUEADO* y el programa termina.

> El usuario se registra en cada ejecución y **no se guarda** de forma permanente.

### 👷 1. Registrar trabajador

Solicita, en este orden: nombre, apellido, DNI (8 dígitos), edad, sueldo base, horas extras, pago por hora extra y años en la empresa. Al finalizar muestra el **código generado**.

**Código automático del trabajador** (método `getCodigo()` de `Trabajador`):

| Parte | Regla |
|---|---|
| Nombre | Primeras 2 letras: la primera en **mayúscula**, la segunda en **minúscula**. |
| Apellido | Primeras 2 letras con el mismo formato. |
| Edad | Se formatea con `%02d` (mínimo dos dígitos). |

Ejemplos: `Martin Lutero, 35` → `MaLu35` · `Daniel Chávez, 20` → `DaCh20`.

Casos especiales según el código:
- Si el nombre o apellido tiene **una sola letra**, se usa solo esa letra en mayúscula (ej.: `J` + `X` + edad `5` → `JX05`).
- El formato se **normaliza** (no conserva el texto original): `martin` genera `Ma`.
- La edad se agrega **completa** con mínimo dos dígitos; una edad de tres cifras produciría tres dígitos en el código.

### 📋 2. Mostrar datos personales
Tabla con N°, código, nombre, apellido, DNI y edad. Si no hay trabajadores, muestra *"No hay trabajadores registrados."*

### 💰 3. Mostrar planilla
Tabla con código, nombre, apellido, DNI, base, extras, bruto, AFP, EsSalud, descuento y neto.

### 🕓 4. Antigüedad en la empresa
Tabla con los años de cada trabajador y un resumen con el **trabajador de mayor antigüedad** y el **promedio de años**.

### 📊 5. Reporte general
Tabla con edad, bruto, AFP, EsSalud, descuento y neto, más un cuadro de **indicadores generales**: total de trabajadores, promedio de sueldo neto, mayor sueldo neto y menor sueldo neto (con el nombre del trabajador).

### 🔎 6. Buscar trabajador por nombre
Compara el nombre ingresado con `equalsIgnoreCase()` (coincidencia **exacta** del nombre, sin distinguir mayúsculas). Muestra una tabla horizontal con 14 columnas: código, nombre, apellido, DNI, edad, base, horas extras, pago por hora extra, bruto, AFP, EsSalud, descuento, neto y años. Si hay varios trabajadores con el mismo nombre, se muestra una tabla por cada coincidencia; si no hay ninguno, informa *"Trabajador no encontrado."*

### 🌐 7. Exportar reportes a HTML
Genera los cuatro reportes descritos en [Generación de reportes HTML](#-generación-de-reportes-html).

### 🚪 8. Salir
Muestra el mensaje *"Gracias por utilizar el sistema."* y termina el programa. Cualquier otro número muestra *"Opción inválida."*

## 🧮 Cálculos de planilla

Todas las fórmulas están centralizadas en la clase `Trabajador`:

| Concepto | Método | Fórmula |
|---|---|---|
| Pago por horas extras | `calcularExtras()` | `horasExtras × pagoHoraExtra` |
| Sueldo bruto | `calcularBruto()` | `sueldoBase + extras` |
| AFP | `calcularAFP()` | `bruto × 0.10` (10 %) |
| EsSalud | `calcularEssalud()` | `bruto × 0.09` (9 %) |
| Descuento total | `calcularDescuento()` | `AFP + EsSalud` |
| Sueldo neto | `calcularNeto()` | `bruto − descuento` |

**Ejemplo** (Martin Lutero): base `6500.00`, 20 horas extras a `10.00`:

```text
Extras    = 20 × 10.00      = 200.00
Bruto     = 6500 + 200      = 6700.00
AFP       = 6700 × 0.10     = 670.00
EsSalud   = 6700 × 0.09     = 603.00
Descuento = 670 + 603       = 1273.00
Neto      = 6700 − 1273     = 5427.00
```

## 🖥️ Ejemplos de funcionamiento

### Cambiar la capacidad de trabajadores

La capacidad se define en el `main` de `Planilla.java`. Para aumentarla o reducirla solo se modifica el número del arreglo:

```java
Trabajador[] trabajadores = new Trabajador[100];
```

Al llegar al límite, el sistema muestra *"Máximo de trabajadores alcanzado."*

![Capacidad de trabajadores](docs/capturas/cambio-capacidad.png)

### Registro de usuario e inicio de sesión

| Registro de usuario | Login |
|---|---|
| ![Registro de usuario](docs/capturas/registro-usuario.png) | ![Login](docs/capturas/login.png) |

### Menú principal

![Menú principal](docs/capturas/menu.png)

### Registro de un trabajador

![Registro de trabajador](docs/capturas/registro-trabajador.png)

### Datos personales

![Datos personales](docs/capturas/datos-personales.png)

### Planilla general

![Planilla general](docs/capturas/planilla-general.png)

### Antigüedad en la empresa

![Antigüedad](docs/capturas/antiguedad.png)

### Reporte general

![Reporte general](docs/capturas/reporte-general.png)

### Búsqueda por nombre

![Búsqueda por nombre](docs/capturas/buscar-trabajador.png)

> 💡 El carácter `�` que aparece en algunos encabezados (por ejemplo, `CÓDIGO` o `N°`) es un problema de codificación de la consola de Windows al mostrar tildes y símbolos; no afecta los cálculos.

## 🚀 Instalación y ejecución

### Requisitos

- **JDK** instalado. El código usa `switch` con flechas (`->`) y `Files.writeString()`, por lo que requiere **Java 14 o superior**.
- *(Opcional)* **Apache NetBeans** para abrir el proyecto.

> ℹ️ El `pom.xml` define `maven.compiler.release` en `27`. Si usas un JDK anterior, cambia ese valor a la versión de tu JDK (14 o superior).

### Clonar el repositorio

```bash
git clone https://github.com/<tu-usuario>/<tu-repositorio>.git
cd <tu-repositorio>
```

### Opción A: Apache NetBeans

1. Abre NetBeans → **File → Open Project** y selecciona la carpeta `SistemaPlanilla`.
2. Abre `Sistema_Planilla/Planilla.java`.
3. Ejecútalo con **clic derecho → Run File** (`Shift + F5`).

> ⚠️ En el `pom.xml` actual, la propiedad `exec.mainClass` apunta a `com.mycompany.sistemaplanilla.SistemaPlanilla`, una clase que **no existe** en el proyecto. Si prefieres usar el botón *Run Project*, cámbiala por `Sistema_Planilla.Planilla`.

### Opción B: Línea de comandos

Desde la carpeta `SistemaPlanilla`:

**Linux / macOS**

```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src/main/java -name "*.java")
java -cp out Sistema_Planilla.Planilla
```

**Windows (CMD)**

```bat
mkdir out
dir /s /b src\main\java\*.java > fuentes.txt
javac -encoding UTF-8 -d out @fuentes.txt
java -cp out Sistema_Planilla.Planilla
```

> La carpeta `reportes_html` se crea en el **directorio desde donde ejecutas el programa**.

### Flujo de uso recomendado

1. Registra un usuario (correo + DNI de 8 dígitos como contraseña) e inicia sesión con los mismos datos.
2. Elige la opción **1** para registrar uno o más trabajadores.
3. Consulta la información con las opciones **2 a 6**.
4. Usa la opción **7** para exportar los reportes y la **8** para salir.

## 🌐 Generación de reportes HTML

Al elegir la opción **7**, el método `ExportarHTML.generarReportes()` realiza lo siguiente:

1. Verifica que existan trabajadores; si no, muestra *"No hay trabajadores registrados para exportar."* y no genera nada.
2. Define la carpeta `reportes_html` con `Paths.get()` y la crea con `Files.createDirectories()` si no existe.
3. Llama a cuatro métodos privados, uno por reporte. Cada uno arma las filas de la tabla con un `StringBuilder`.
4. Convierte cada dato en una celda con el método `td()`, que aplica `escapar()` para reemplazar los caracteres `& < > " '` por sus entidades HTML.
5. Envuelve el contenido en una estructura HTML básica (`plantilla()`) con `<!DOCTYPE html>`, `lang='es'` y `charset='UTF-8'`.
6. Guarda cada archivo con `Files.writeString()` usando `StandardCharsets.UTF_8`.
7. Muestra la ruta absoluta de la carpeta generada. Los errores de escritura se capturan con `try-catch (IOException)`.

| Archivo | Contenido |
|---|---|
| `Trabajadores.html` | N°, código, nombre, apellido, DNI y edad. |
| `PlanillaGeneral.html` | Base, extras, bruto, AFP, EsSalud, descuento y neto (montos con formato `S/ 0.00`). |
| `Antiguedad.html` | Años por trabajador y resumen (mayor antigüedad y promedio). |
| `ReporteGeneral.html` | Indicadores (total, promedio, mayor y menor neto) y tabla de detalle. |

Los reportes usan únicamente etiquetas HTML (`<table>`, `<tr>`, `<th>`, `<td>`, `<h1>`, `<ul>`…) con los atributos `border`, `cellpadding` y `cellspacing` en la tabla. **No se utiliza CSS ni JavaScript.** Cada exportación **sobrescribe** los archivos existentes, y se pueden abrir en cualquier navegador. En la carpeta [`reportes_html/`](reportes_html) se incluyen ejemplos generados.

> ℹ️ La **búsqueda individual (opción 6) no se exporta a HTML**: esa funcionalidad no está implementada.

## ⚠️ Limitaciones actuales

- **Sin persistencia:** los trabajadores y el usuario se pierden al cerrar el programa.
- **Entrada numérica sin control de errores:** la edad, el sueldo, las horas, el pago por hora, los años y la opción del menú se leen con `nextInt()`/`nextDouble()` sin `try-catch`; si se escribe texto en lugar de un número, el programa se interrumpe con una excepción.
- **Sin validación de rangos:** no se verifican valores negativos ni edades razonables, y el nombre y el apellido pueden quedar vacíos.
- **Validación de correo básica:** solo comprueba que contenga `@` y `.`.
- **Búsqueda por nombre exacto:** no admite coincidencias parciales ni búsqueda por apellido o DNI.
- **Porcentajes fijos en el código:** AFP (10 %) y EsSalud (9 %) están escritos directamente en `Trabajador`; ambos se aplican como descuento sobre el sueldo bruto, tal como lo implementa el programa.

## 🔮 Posibles mejoras futuras

> Las siguientes ideas son **propuestas**; no forman parte de las funcionalidades actuales.

- Guardar usuarios y trabajadores en archivos o en una base de datos.
- Manejar `InputMismatchException` y validar rangos de valores numéricos.
- Exportar el resultado de la búsqueda individual a un HTML independiente.
- Permitir búsqueda parcial y por otros campos (apellido, DNI, código).
- Reemplazar el arreglo fijo por una colección dinámica (`ArrayList<Trabajador>`).
- Unificar las dos copias de `UtilTabla` y alinear los nombres de carpeta y paquete (`Clases/` ↔ `Sistema`).
- Definir los porcentajes de AFP y EsSalud como constantes configurables.
- Corregir la propiedad `exec.mainClass` del `pom.xml`.
- Incorporar pruebas unitarias para los métodos de cálculo.
- Opciones para editar y eliminar trabajadores.

## 👤 Autor

**Felipe Jesús Quilca Tito**
Estudiante de Ingeniería de Sistemas – Universidad Tecnológica del Perú (UTP)

---

⭐ Proyecto con fines académicos.
