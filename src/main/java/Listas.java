import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/*
 * CONCEPTO: ArrayList (listas dinámicas)
 *
 * Un ArrayList es como un arreglo, pero su tamaño CRECE y se ENCOGE solo
 * al agregar o quitar elementos. Está en java.util, así que hay que importarlo.
 *
 * Arreglo vs. ArrayList:
 *
 *                     Arreglo                 ArrayList
 *   Tamaño            Fijo                    Dinámico
 *   Crear             int[] a = new int[3];   ArrayList<Integer> l = new ArrayList<>();
 *   Leer              a[0]                    l.get(0)
 *   Cambiar           a[0] = 5;               l.set(0, 5);
 *   Tamaño            a.length                l.size()
 *   Imprimir          Arrays.toString(a)      System.out.println(l)
 *   Tipos             Primitivos y objetos    Solo objetos (Integer, no int)
 *
 * Consideraciones:
 *   - El tipo va entre < > y se llama "genérico": ArrayList<String>.
 *     En el lado derecho se puede dejar vacío: new ArrayList<>() (operador diamante).
 *   - NO acepta tipos primitivos. Se usan sus "clases envoltorio" (wrapper):
 *       int -> Integer   double -> Double   char -> Character   boolean -> Boolean
 *     Java convierte entre ellos solo (autoboxing / unboxing).
 *   - Se declara normalmente como List<String> lista = new ArrayList<>();
 *     List es la "interfaz" (qué puede hacer) y ArrayList la implementación (cómo lo hace).
 *   - Los índices empiezan en 0, igual que en los arreglos. Un índice inválido lanza
 *     IndexOutOfBoundsException.
 *   - CUIDADO con remove en listas de Integer:
 *       remove(1)                  -> quita el elemento en la POSICIÓN 1
 *       remove(Integer.valueOf(1)) -> quita el elemento con VALOR 1
 *   - No elimines elementos dentro de un for-each: lanza ConcurrentModificationException.
 *     Usa removeIf(...).
 *   - contains, indexOf y remove(objeto) comparan con .equals(), no con ==.
 *   - List.of(...) crea una lista INMUTABLE: no se puede agregar, quitar ni cambiar.
 *   - ¿Cuándo usar cada uno? Arreglo si el tamaño es fijo y conocido;
 *     ArrayList si no sabes cuántos elementos habrá o van a cambiar.
 */
public class Listas {

    static void ejecutar() {
        Consola.titulo("ArrayList");

        // ---------- Crear y agregar ----------
        List<String> names = new ArrayList<>();
        names.add("Alex");          // agrega al final
        names.add("Fer");
        names.add("Isa");
        names.add(1, "Elliot");     // inserta en la posición 1 y recorre los demás
        System.out.println("Lista: " + names);          // se imprime directo
        System.out.println("Tamaño: " + names.size());

        // ---------- Leer y cambiar ----------
        System.out.println("names.get(0): " + names.get(0));
        names.set(0, "Alexis");     // reemplaza el elemento en la posición 0
        System.out.println("Después de set: " + names);

        // ---------- Buscar ----------
        System.out.println("¿Contiene Fer?: " + names.contains("Fer"));
        System.out.println("Posición de Isa: " + names.indexOf("Isa"));
        System.out.println("Posición de Juan: " + names.indexOf("Juan")); // -1 = no está
        System.out.println("¿Está vacía?: " + names.isEmpty());

        // ---------- Eliminar ----------
        names.remove("Elliot");     // por valor
        names.remove(0);            // por posición
        System.out.println("Después de remove: " + names);

        // ---------- Recorrer ----------
        // for-each: lo más común para leer.
        for (String name : names) {
            System.out.println("Hola " + name);
        }
        // for con índice: cuando necesitas la posición.
        for (int i = 0; i < names.size(); i++) {
            System.out.println(i + ": " + names.get(i));
        }

        // ---------- Números: clases envoltorio ----------
        List<Integer> numbers = new ArrayList<>(); // Integer, NO int
        numbers.add(30);            // autoboxing: el int 30 se convierte en Integer
        numbers.add(10);
        numbers.add(20);
        numbers.add(1);
        int first = numbers.get(0); // unboxing: Integer -> int
        System.out.println("Números: " + numbers + ", primero: " + first);

        // La trampa de remove con Integer:
        numbers.remove(1);                  // quita la POSICIÓN 1 (el 10)
        System.out.println("remove(1): " + numbers);
        numbers.remove(Integer.valueOf(1)); // quita el VALOR 1
        System.out.println("remove(Integer.valueOf(1)): " + numbers);

        // Sumar con for-each (igual que con arreglos).
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        System.out.println("Suma: " + sum);

        // ---------- Ordenar ----------
        List<Integer> scores = new ArrayList<>(List.of(50, 10, 40, 20));
        Collections.sort(scores);                 // de menor a mayor
        System.out.println("Ordenada: " + scores);
        scores.sort(Collections.reverseOrder());  // de mayor a menor
        System.out.println("Al revés: " + scores);
        System.out.println("Máximo: " + Collections.max(scores)
                + ", mínimo: " + Collections.min(scores));

        // ---------- Eliminar mientras se recorre: removeIf ----------
        // ❌ Esto lanzaría ConcurrentModificationException:
        // for (int score : scores) { if (score < 30) scores.remove(score); }
        // ✅ removeIf recibe una condición (lambda: "score -> score < 30"
        //    se lee "para cada score, ¿es menor a 30?") y quita los que la cumplen.
        scores.removeIf(score -> score < 30);
        System.out.println("removeIf(< 30): " + scores);

        // ---------- Recorrer con forEach y lambda ----------
        // Forma corta de recorrer; la verás mucho en código moderno.
        names.forEach(name -> System.out.println("forEach: " + name));

        // ---------- Listas inmutables con List.of ----------
        List<String> days = List.of("Lunes", "Martes", "Miércoles");
        System.out.println("Inmutable: " + days);
        // days.add("Jueves"); // <- UnsupportedOperationException

        // ---------- Convertir entre arreglo y lista ----------
        String[] colorsArray = {"rojo", "verde", "azul"};
        List<String> colors = new ArrayList<>(Arrays.asList(colorsArray)); // arreglo -> lista
        colors.add("negro");        // ya puede crecer
        String[] backToArray = colors.toArray(new String[0]);                // lista -> arreglo
        System.out.println("Lista: " + colors + ", arreglo: " + Arrays.toString(backToArray));

        // ---------- Otros métodos útiles ----------
        List<String> copy = new ArrayList<>(colors); // copia independiente
        copy.addAll(List.of("blanco", "gris"));      // agrega varios
        System.out.println("addAll: " + copy);
        copy.clear();                                // vacía la lista
        System.out.println("Después de clear: " + copy + ", vacía: " + copy.isEmpty());
    }
}
