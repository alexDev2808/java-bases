/*
 * CONCEPTO: LA CLASE Math
 *
 * Math trae funciones matemáticas listas para usar. No hace falta importarla
 * porque está en java.lang (paquete que Java importa automáticamente),
 * y sus métodos son static: se usan directo, Math.metodo(...).
 *
 * Consideraciones:
 *   - Math.pow siempre devuelve double, aunque uses enteros: 2^3 = 8.0
 *   - Math.random() da un double entre 0.0 (incluido) y 1.0 (EXCLUIDO).
 *     Fórmula para un entero entre 0 y N: (int) (Math.random() * (N + 1))
 *   - Math.round redondea al entero más cercano y devuelve long (con double).
 *   - Otras útiles: Math.sqrt (raíz), Math.abs (valor absoluto),
 *     Math.min, Math.ceil (redondea hacia arriba), Math.floor (hacia abajo).
 */
public class OperacionesMath {

    static void ejecutar() {
        Consola.titulo("Clase Math");

        int base = 2;
        int exponent = 3;
        // No hace falta el (double): int se convierte solo a double.
        double result = Math.pow(base, exponent);
        System.out.println("2^3 = " + result);

        // Número aleatorio entre 0.0 y 10.999...
        double randomNumber = Math.random() * 11;
        System.out.println("aleatorio: " + randomNumber);
        // (int) corta los decimales: 7.8 -> 7
        System.out.println("con (int): " + (int) randomNumber);
        // Math.round redondea: 7.8 -> 8
        System.out.println("con Math.round: " + Math.round(randomNumber));

        int a = 10;
        int b = 20;
        System.out.println("El numero mas grande es: " + Math.max(a, b));
        System.out.println("El numero mas pequeño es: " + Math.min(a, b));
        System.out.println("Raíz cuadrada de 16: " + Math.sqrt(16));
    }
}
