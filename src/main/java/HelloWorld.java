/*
 * CONCEPTO: SALIDA POR CONSOLA (imprimir texto)
 *
 * - Todo el código en Java vive dentro de una clase.
 * - Una clase "public" debe llamarse IGUAL que su archivo (HelloWorld -> HelloWorld.java),
 *   respetando mayúsculas y minúsculas.
 * - Cada instrucción termina con punto y coma (;).
 *
 * Consideraciones:
 *   - System.out.println  imprime y salta de línea.
 *   - System.out.print    imprime SIN saltar de línea.
 *   - Los textos (String) van entre comillas dobles "...".
 *   - Java distingue mayúsculas: "system.out.println" (con s minúscula) es un error.
 */
public class HelloWorld {

    static void ejecutar() {
        Consola.titulo("Hola Mundo");

        System.out.println("Hola Java!");
        System.out.print("Esto no salta de línea... ");
        System.out.println("por eso sigo en la misma.");
    }
}
