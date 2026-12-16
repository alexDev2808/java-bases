/*
 * CONCEPTO: TIPOS DE DATOS PRIMITIVOS
 *
 * Java tiene 8 tipos primitivos (guardan el valor directamente):
 *
 *   Tipo     Tamaño   Rango / uso                            Ejemplo
 *   byte     8 bits   -128 a 127                             byte b = 127;
 *   short   16 bits   -32,768 a 32,767                       short s = 3000;
 *   int     32 bits   aprox. -2,100 millones a 2,100 millones int i = 25;
 *   long    64 bits   enteros muy grandes (lleva L al final) long l = 9000000000L;
 *   float   32 bits   decimales, ~7 dígitos de precisión     float f = 9.5f;
 *   double  64 bits   decimales, ~15 dígitos (el más usado)  double d = 9.5;
 *   char    16 bits   UN carácter, comillas simples          char c = 'M';
 *   boolean  -        true o false                           boolean ok = true;
 *
 * Consideraciones:
 *   - String NO es primitivo, es una clase (por eso empieza con mayúscula).
 *   - Un número decimal escrito tal cual (9.5) es double; para float necesita "f".
 *   - Un entero escrito tal cual es int; si es mayor a ~2,100 millones necesita "L" (long).
 *   - Si pasas el límite de un tipo hay OVERFLOW: el valor "da la vuelta" sin avisar
 *     (127 + 1 en un byte se vuelve -128).
 *   - float y double no son exactos: 0.1 + 0.2 da 0.30000000000000004.
 *     Para dinero se usa BigDecimal.
 *   - 'M' (char, comillas simples) es distinto de "M" (String, comillas dobles).
 */
public class TiposPrimitivos {

    static void ejecutar() {
        Consola.titulo("Tipos primitivos");

        byte theByte = 127;
        long population = 8_000_000_000L; // el guion bajo solo ayuda a leer el número
        float grade = 9.5f;
        double price = 19.99;
        char gender = 'M';

        // boolean guarda el resultado de una comparación (>=, <=, >, <, ==, !=).
        boolean check = grade >= 9.2f;

        System.out.println("byte: " + theByte);
        System.out.println("long: " + population);
        System.out.println("float: " + grade);
        System.out.println("double: " + price);
        System.out.println("char: " + gender);
        System.out.println("boolean (grade >= 9.2): " + check);

        // Ejemplo de imprecisión de los decimales:
        System.out.println("0.1 + 0.2 = " + (0.1 + 0.2));
    }
}
