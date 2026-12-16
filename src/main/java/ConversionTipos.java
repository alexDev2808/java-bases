/*
 * CONCEPTO: CONVERSIÓN DE TIPOS (casting)
 *
 * 1) Conversión IMPLÍCITA (widening / ensanchamiento):
 *    De un tipo "pequeño" a uno "grande". Java la hace solo porque no se pierde nada.
 *        byte -> short -> int -> long -> float -> double
 *
 * 2) Conversión EXPLÍCITA (narrowing / casting):
 *    De un tipo "grande" a uno "pequeño". Hay que escribir el tipo entre paréntesis,
 *    porque se puede PERDER información y Java te obliga a hacerlo a propósito.
 *
 * Consideraciones:
 *   - (int) 7.9 da 7: el casting CORTA los decimales, no redondea.
 *   - Si el valor no cabe en el nuevo tipo, el resultado es incorrecto: (byte) 200 da -56.
 *   - Entre int: 7 / 2 da 3 (división entera). Para obtener 3.5 al menos uno
 *     debe ser decimal: 7 / 2.0 o (double) 7 / 2.
 *   - Convertir texto a número NO es casting: se usa Integer.parseInt("25"),
 *     Double.parseDouble("9.5"), etc.
 */
public class ConversionTipos {

    static void ejecutar() {
        Consola.titulo("Conversión de tipos");

        // Implícita: el int cabe en un double, se convierte solo. Imprime 90.0
        int speed = 90;
        double numDollars = speed;
        System.out.println("implícita int -> double: " + numDollars);

        // Explícita: aquí no es obligatoria (int -> double), pero se puede escribir.
        double dollars = (double) speed;
        System.out.println("explícita (double): " + dollars);

        // Explícita obligatoria: de double a int se pierden los decimales.
        double average = 7.9;
        int truncated = (int) average;
        System.out.println("(int) 7.9 = " + truncated);

        // División entera vs. decimal.
        System.out.println("7 / 2 = " + (7 / 2));
        System.out.println("7 / 2.0 = " + (7 / 2.0));

        // De texto a número.
        int fromText = Integer.parseInt("25");
        System.out.println("Integer.parseInt(\"25\") + 5 = " + (fromText + 5));
    }
}
