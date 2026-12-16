/*
 * CONCEPTO: CICLOS (repetir código)
 *
 *   for        -> cuando sabes CUÁNTAS veces repetir (o necesitas el índice).
 *   while      -> repite MIENTRAS la condición sea true; puede no ejecutarse nunca.
 *   do-while   -> igual que while, pero se ejecuta AL MENOS UNA VEZ
 *                 (revisa la condición al final).
 *   for-each   -> recorre todos los elementos de un arreglo, sin índice.
 *
 * Consideraciones:
 *   - CICLO INFINITO: si la condición nunca se vuelve false, el programa nunca
 *     termina. En un while, asegúrate de que algo cambie dentro del ciclo.
 *   - Error "por uno" (off-by-one): para recorrer un arreglo usa i < arreglo.length,
 *     NO i <= arreglo.length (eso lanza ArrayIndexOutOfBoundsException).
 *   - break   -> sale del ciclo por completo.
 *     continue -> salta el resto de la vuelta actual y pasa a la siguiente.
 *   - Una variable declarada dentro del ciclo (como i en el for) no existe fuera de él.
 *   - En un for-each la variable es una COPIA del elemento: modificarla no cambia
 *     el arreglo. Para modificar elementos usa un for con índice.
 *   - i++ es lo mismo que i = i + 1.  i += 2 es lo mismo que i = i + 2.
 */
public class Ciclos {

    static void ejecutar() {
        Consola.titulo("Ciclos");

        // ---------- for ----------
        // for (inicio; condición; actualización)
        System.out.print("for del 1 al 5: ");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // Contando hacia atrás, de 2 en 2.
        System.out.print("for de 10 a 0 de 2 en 2: ");
        for (int i = 10; i >= 0; i -= 2) {
            System.out.print(i + " ");
        }
        System.out.println();

        // ---------- while ----------
        int count = 3;
        while (count > 0) {
            System.out.println("while, cuenta regresiva: " + count);
            count--; // sin esta línea sería un ciclo infinito
        }

        // ---------- do-while ----------
        // Aunque la condición es false desde el inicio, se ejecuta una vez.
        int attempts = 10;
        do {
            System.out.println("do-while se ejecuta al menos una vez (attempts = " + attempts + ")");
            attempts++;
        } while (attempts < 5);

        // ---------- break y continue ----------
        System.out.print("continue salta los pares, break se detiene en 9: ");
        for (int i = 1; i <= 20; i++) {
            if (i % 2 == 0) {   // % es el residuo de la división: par si i % 2 == 0
                continue;       // salta a la siguiente vuelta
            }
            if (i > 9) {
                break;          // sale del ciclo
            }
            System.out.print(i + " ");
        }
        System.out.println();

        // ---------- Ciclos anidados ----------
        // Por cada vuelta del ciclo de afuera, el de adentro da todas sus vueltas.
        System.out.println("Tabla de multiplicar del 1 al 3:");
        for (int row = 1; row <= 3; row++) {
            for (int col = 1; col <= 3; col++) {
                System.out.print(row * col + "\t"); // \t es un tabulador
            }
            System.out.println();
        }

        recorrerArreglos();
        forEach();
    }

    /*
     * RECORRER ARREGLOS
     *
     * - for con índice: cuando necesitas la posición, recorrer al revés
     *   o MODIFICAR los elementos.
     * - for-each: cuando solo necesitas LEER cada elemento. Es más corto
     *   y evita errores de índice.
     */
    static void recorrerArreglos() {
        Consola.titulo("Recorrer arreglos");

        String[] names = {"Alex", "Fer", "Isa"};
        int[] numbers = {13, 51, 51, 15, 562, 2};

        // for con índice: i va de 0 a length - 1.
        for (int i = 0; i < names.length; i++) {
            System.out.println("Posición " + i + ": " + names[i]);
        }

        // for-each: "por cada name en names".
        for (String name : names) {
            System.out.println("Hola " + name);
        }

        // Recorrer al revés.
        System.out.print("Al revés: ");
        for (int i = names.length - 1; i >= 0; i--) {
            System.out.print(names[i] + " ");
        }
        System.out.println();

        // Sumar y sacar promedio (acumulador).
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        // (double) para que la división tenga decimales.
        double average = (double) sum / numbers.length;
        System.out.println("Suma: " + sum + ", promedio: " + average);

        // Buscar el mayor: se empieza con el primer elemento y se compara con los demás.
        int max = numbers[0];
        for (int number : numbers) {
            if (number > max) {
                max = number;
            }
        }
        System.out.println("Mayor: " + max);

        // Buscar un elemento y detenerse al encontrarlo.
        String target = "Fer";
        int foundAt = -1; // -1 significa "no encontrado"
        for (int i = 0; i < names.length; i++) {
            if (names[i].equals(target)) {
                foundAt = i;
                break; // ya no tiene caso seguir buscando
            }
        }
        System.out.println(target + " está en la posición: " + foundAt);

        // Modificar elementos: necesita índice (el for-each no cambia el arreglo).
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = numbers[i] * 2;
        }
        System.out.println("Duplicados: " + java.util.Arrays.toString(numbers));

        // Contar elementos que cumplen una condición.
        int evens = 0;
        for (int number : numbers) {
            if (number % 2 == 0) {
                evens++;
            }
        }
        System.out.println("Cantidad de pares: " + evens);
    }

    /*
     * FOR-EACH (for mejorado)
     *
     * Sintaxis:   for (Tipo variable : arreglo) { ... }
     * Se lee:     "por cada variable EN arreglo"
     *
     * En cada vuelta, la variable toma el valor del siguiente elemento, desde
     * el primero hasta el último. No hay índice, ni condición, ni i++.
     *
     * CONVIENE usarlo cuando:
     *   - Solo necesitas LEER cada elemento (imprimir, sumar, buscar, contar).
     *   - Vas a recorrer TODOS los elementos, del primero al último.
     *   - No te importa la posición del elemento.
     *   Ventajas: es más corto, más fácil de leer y no puedes equivocarte con
     *   el índice (no existe el error de i <= length).
     *
     * NO conviene (usa un for con índice) cuando:
     *   - Necesitas MODIFICAR los elementos del arreglo.
     *   - Necesitas la POSICIÓN (ej. "el elemento 2 es...").
     *   - Quieres recorrer AL REVÉS o saltando elementos (de 2 en 2).
     *   - Solo quieres recorrer una PARTE del arreglo.
     *   - Necesitas comparar un elemento con el SIGUIENTE o el anterior.
     *   - Recorres DOS arreglos al mismo tiempo usando la misma posición.
     *
     * Consideraciones:
     *   - El tipo de la variable debe coincidir con el tipo del arreglo
     *     (int[] -> int, String[] -> String). También puedes usar var.
     *   - La variable es una COPIA del valor: asignarle algo no cambia el arreglo.
     *   - Sí puedes usar break y continue.
     *   - Funciona con arreglos y con colecciones (ArrayList, etc., que verás después).
     *   - Si el arreglo es null lanza NullPointerException; si está vacío, no entra.
     */
    static void forEach() {
        Consola.titulo("For-each");

        // ---------- Leer e imprimir ----------
        String[] fruits = {"Manzana", "Pera", "Uva"};
        for (String fruit : fruits) {
            System.out.println("Fruta: " + fruit);
        }

        // ---------- Con var (Java deduce el tipo) ----------
        double[] prices = {19.99, 5.50, 120.00};
        for (var price : prices) {
            System.out.println("Precio: $" + price);
        }

        // ---------- Acumular: sumar el total ----------
        double total = 0;
        for (double price : prices) {
            total += price;
        }
        System.out.println("Total: $" + total);

        // ---------- Filtrar con if ----------
        int[] ages = {12, 25, 17, 40, 8, 19};
        System.out.print("Mayores de edad: ");
        for (int age : ages) {
            if (age >= 18) {
                System.out.print(age + " ");
            }
        }
        System.out.println();

        // ---------- ¿Existe algún elemento? (con break) ----------
        boolean hasMinor = false;
        for (int age : ages) {
            if (age < 18) {
                hasMinor = true;
                break; // ya lo encontramos, no hace falta seguir
            }
        }
        System.out.println("¿Hay algún menor?: " + hasMinor);

        // ---------- Recorrer las letras de un String ----------
        // toCharArray() convierte el texto en un arreglo de char.
        String word = "programacion";
        int vowels = 0;
        for (char letter : word.toCharArray()) {
            if ("aeiou".indexOf(letter) != -1) { // indexOf da -1 si no encuentra la letra
                vowels++;
            }
        }
        System.out.println("Vocales en \"" + word + "\": " + vowels);

        // ---------- Arreglo de 2 dimensiones (matriz) ----------
        // Una matriz es un arreglo de arreglos: el for-each de afuera
        // toma cada FILA (int[]) y el de adentro cada número de esa fila.
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6}
        };
        System.out.println("Matriz:");
        for (int[] row : matrix) {
            for (int value : row) {
                System.out.print(value + "\t");
            }
            System.out.println();
        }

        // ---------- ERROR COMÚN: intentar modificar con for-each ----------
        int[] scores = {1, 2, 3};
        for (int score : scores) {
            score = score * 10; // solo cambia la copia, el arreglo queda igual
        }
        System.out.println("Después de for-each: " + java.util.Arrays.toString(scores)); // [1, 2, 3]

        // Lo correcto: for con índice.
        for (int i = 0; i < scores.length; i++) {
            scores[i] = scores[i] * 10;
        }
        System.out.println("Después de for con índice: " + java.util.Arrays.toString(scores)); // [10, 20, 30]

        // ---------- Casos donde NO conviene: se necesita el índice ----------
        // Recorrer dos arreglos en paralelo (misma posición en ambos).
        String[] students = {"Alex", "Fer", "Isa"};
        double[] grades = {9.5, 8.0, 7.5};
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i] + " sacó " + grades[i]);
        }

        // Comparar cada elemento con el siguiente.
        int[] temps = {18, 21, 19, 25};
        for (int i = 0; i < temps.length - 1; i++) {
            if (temps[i + 1] > temps[i]) {
                System.out.println("Subió de " + temps[i] + " a " + temps[i + 1]);
            }
        }
    }
}
