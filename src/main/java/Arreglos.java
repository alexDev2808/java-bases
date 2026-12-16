// Arrays es una clase de utilidades para arreglos; hay que importarla de java.util.
import java.util.Arrays;

/*
 * CONCEPTO: ARREGLOS (arrays)
 *
 * Un arreglo guarda VARIOS valores del MISMO tipo en una sola variable.
 *
 * Consideraciones:
 *   - El TAMAÑO es FIJO: una vez creado no puede crecer ni encogerse.
 *     Si necesitas una lista que crezca, más adelante verás ArrayList.
 *   - Los índices empiezan en 0. El último elemento está en arreglo.length - 1.
 *   - Acceder a un índice que no existe lanza ArrayIndexOutOfBoundsException
 *     (el programa se detiene con error).
 *   - length es una PROPIEDAD (sin paréntesis): numbers.length
 *     En String es un MÉTODO: "hola".length()
 *   - Al crearlo solo con tamaño, se llena con valores por defecto:
 *     0 para números, false para boolean, null para String/objetos.
 *   - Imprimir el arreglo directo muestra algo como "[I@1b6d3586" (su dirección
 *     en memoria); para ver el contenido usa Arrays.toString(arreglo).
 */
public class Arreglos {

    static void ejecutar() {
        Consola.titulo("Arreglos");

        // Forma 1: dando los valores directamente.
        int[] numbers = {13, 51, 51, 15, 562, 2};
        String[] names = {"Alex", "Fer", "Isa"};
        int[] years = {1920, 2402, 1800, 1743};

        // Forma 2: indicando solo el tamaño (se llena con valores por defecto).
        double[] numDoubles = new double[3];

        System.out.println(Arrays.toString(numbers));
        System.out.println(Arrays.toString(names));
        System.out.println(Arrays.toString(years));
        System.out.println("por defecto: " + Arrays.toString(numDoubles));

        // Leer por índice: numbers[3] es el CUARTO elemento -> 15
        System.out.println("numbers[3] = " + numbers[3]);

        // Modificar por índice.
        numDoubles[0] = 4.5;
        System.out.println("después de asignar: " + Arrays.toString(numDoubles));

        // Tamaño y último elemento.
        System.out.println("tamaño: " + numbers.length);
        System.out.println("último: " + numbers[numbers.length - 1]);

        // System.out.println(numbers[6]); // <- ArrayIndexOutOfBoundsException
    }
}
