/*
 * ============================================================
 *  CLASE Main: EL PUNTO DE ENTRADA DEL PROGRAMA
 * ============================================================
 *
 * ¿Qué es el método main?
 *   Cuando ejecutas un programa, la JVM (la máquina virtual de Java) necesita saber
 *   POR DÓNDE EMPEZAR. Siempre busca un método llamado exactamente "main"
 *   y ejecuta lo que haya dentro, de arriba hacia abajo. Cuando main termina,
 *   el programa termina.
 *
 * ¿Por qué es importante tener una clase Main?
 *   - Sin un método main, la clase NO se puede ejecutar: solo puede ser usada por otras.
 *   - Tener UNA clase dedicada a arrancar el programa mantiene el orden: cada concepto
 *     vive en su propia clase (Variables, Arreglos, etc.) y Main solo decide
 *     QUÉ se ejecuta y EN QUÉ ORDEN. Main es el "director de orquesta".
 *   - Al crecer el proyecto, alguien nuevo sabe exactamente dónde inicia todo.
 *
 * Consideraciones:
 *   - Formas válidas de escribir main:
 *       public static void main(String[] args)  -> la forma clásica, funciona en todas las versiones.
 *       static void main()                      -> forma simplificada, disponible desde Java 25
 *                                                  (este proyecto usa Java 26).
 *   - "static" significa que el método pertenece a la clase y no a un objeto,
 *     por eso la JVM puede llamarlo sin crear antes un "new Main()".
 *   - "void" significa que main no devuelve ningún valor.
 *   - "String[] args" recibe los argumentos que se pasan desde la terminal
 *     (ej. java Main hola mundo -> args = {"hola", "mundo"}).
 *   - Técnicamente cualquier clase puede tener su propio main, pero lo normal
 *     es que la aplicación tenga un solo punto de entrada.
 */
public class Main {

    static void main() {
        // Llamamos al método de cada clase con: NombreClase.nombreMetodo();
        // Como esos métodos son "static", no necesitamos crear objetos.
        HelloWorld.ejecutar();
        Variables.ejecutar();
        TiposPrimitivos.ejecutar();
        ConversionTipos.ejecutar();
        OperacionesMath.ejecutar();
        Arreglos.ejecutar();
        Condicionales.ejecutar();
        Ciclos.ejecutar();
        Listas.ejecutar();

        // Entradas va al final porque se detiene a esperar que el usuario escriba.
        Entradas.ejecutar();
    }
}
