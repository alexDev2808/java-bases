/*
 * CONCEPTO: VARIABLES, var Y CONSTANTES
 *
 * Una variable es un espacio en memoria con un nombre, un tipo y un valor:
 *     tipo nombre = valor;
 *
 * Consideraciones:
 *   - Java es de TIPADO ESTÁTICO: el tipo de una variable no puede cambiar.
 *     Si age es int, nunca podrá guardar un texto.
 *   - Una variable local debe tener valor antes de usarse, o no compila.
 *   - Nombres en camelCase (userName, numDollars). No pueden empezar con número
 *     ni ser palabras reservadas (class, int, public...).
 *   - El alcance (scope) de una variable es el bloque { } donde se declara:
 *     fuera de él no existe.
 */
public class Variables {

    static void ejecutar() {
        Consola.titulo("Variables");

        // String guarda texto. int guarda números enteros.
        String username = "admin";
        int age = 25;

        // Las variables normales se pueden reasignar (con un valor del mismo tipo).
        username = "jtenorio";
        System.out.println("username: " + username + ", age: " + age);

        // var: Java deduce el tipo a partir del valor (inferencia de tipos).
        // Consideraciones de var:
        //   - Solo funciona en variables locales (dentro de un método).
        //   - Es obligatorio darle valor al declararla: "var x;" no compila.
        //   - El tipo queda fijo: surname ES un String para siempre.
        var surname = "Hernandez"; // String
        var temperature = 20;      // int
        System.out.println("surname: " + surname + ", temperature: " + temperature);

        // final: una vez asignado, el valor no puede cambiar (constante).
        // Por convención, las constantes se escriben en MAYUSCULAS_CON_GUION_BAJO.
        final int SPEED_LIMIT = 220;
        // SPEED_LIMIT = 300;  // <- error de compilación: no se puede reasignar
        System.out.println("SPEED_LIMIT: " + SPEED_LIMIT);
    }
}
