// Scanner permite leer lo que el usuario escribe en la consola (está en java.util).
import java.util.Scanner;

/*
 * CONCEPTO: ENTRADA DE DATOS CON Scanner
 *
 * Consideraciones:
 *   - El programa se DETIENE en cada lectura hasta que el usuario presiona Enter.
 *   - nextLine() lee la línea completa (con espacios).
 *     next() lee solo una palabra (hasta el primer espacio).
 *   - nextInt() / nextDouble() leen números. Si el usuario escribe algo que no es
 *     número, se lanza InputMismatchException y el programa se detiene.
 *   - TRAMPA COMÚN: nextInt() lee el número pero deja el Enter pendiente.
 *     Si después llamas a nextLine(), leerá ese Enter y devolverá "" (vacío).
 *     Solución: llamar un nextLine() extra después de nextInt() para "limpiar".
 *   - Crea un solo Scanner sobre System.in para todo el programa. Si lo cierras
 *     con sc.close(), también se cierra System.in y ya no podrás leer más.
 *   - Muestra un mensaje antes de leer, para que el usuario sepa qué escribir.
 */
public class Entradas {

    static void ejecutar() {
        Consola.titulo("Entradas");

        // Creamos un Scanner conectado a la entrada estándar (el teclado).
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cómo te llamas? ");
        String name = sc.nextLine();

        System.out.print("¿Cuántos años tienes? ");
        int age = sc.nextInt();
        sc.nextLine(); // limpia el Enter que dejó nextInt()

        System.out.println("Hola " + name + ", tienes " + age + " años");
    }
}
