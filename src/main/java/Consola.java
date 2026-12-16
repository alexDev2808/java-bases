/*
 * CLASE DE UTILIDADES: Consola
 *
 * Agrupa métodos de apoyo para imprimir en consola que usan varias clases.
 * Así Main solo se encarga de arrancar el programa, y las demás clases
 * no dependen de Main.
 *
 * Consideraciones:
 *   - Sus métodos son "static": se usan con Consola.metodo(...) sin crear objetos,
 *     igual que Math.max(...) o Arrays.toString(...).
 *   - No tienen modificador de acceso (acceso "por defecto"), así que los puede usar
 *     cualquier clase del mismo paquete. Para usarlos desde otro paquete
 *     tendrían que ser "public".
 */
public class Consola {

    // Imprime un título para separar visualmente cada concepto.
    static void titulo(String texto) {
        System.out.println();
        System.out.println("===== " + texto + " =====");
    }
}
