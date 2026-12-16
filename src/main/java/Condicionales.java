/*
 * CONCEPTO: CONDICIONALES (tomar decisiones)
 *
 * Permiten ejecutar un bloque de código SOLO si se cumple una condición (un boolean).
 *
 * Operadores de comparación:  ==  !=  >  <  >=  <=
 * Operadores lógicos:
 *   &&  (Y)   -> true si AMBAS condiciones son true
 *   ||  (O)   -> true si AL MENOS UNA es true
 *   !   (NO)  -> invierte el valor: !true es false
 *
 * Consideraciones:
 *   - "=" asigna un valor; "==" compara. if (x = 5) es un error.
 *   - Para comparar Strings usa .equals(), NO ==.
 *     == compara si son el mismo objeto en memoria, no si tienen el mismo texto.
 *     .equalsIgnoreCase() compara ignorando mayúsculas.
 *   - && y || son de "cortocircuito": si con la primera condición ya se sabe
 *     el resultado, la segunda NO se evalúa.
 *   - En un if / else if / else solo se ejecuta el PRIMER bloque que se cumpla,
 *     por eso el orden de las condiciones importa.
 *   - Usa siempre llaves { } aunque el bloque tenga una sola línea: evita errores.
 *   - En el switch clásico (con ":") hay que poner break, o "se cae" al siguiente caso.
 *     El switch con flechas (->) no necesita break.
 */
public class Condicionales {

    static void ejecutar() {
        Consola.titulo("Condicionales");

        // ---------- if / else ----------
        int age = 20;
        if (age >= 18) {
            System.out.println("Eres mayor de edad");
        } else {
            System.out.println("Eres menor de edad");
        }

        // ---------- if / else if / else ----------
        // Se evalúan en orden y solo entra al PRIMERO que se cumpla.
        double grade = 8.7;
        if (grade >= 9) {
            System.out.println("Calificación: Excelente");
        } else if (grade >= 8) {
            System.out.println("Calificación: Muy bien");
        } else if (grade >= 6) {
            System.out.println("Calificación: Aprobado");
        } else {
            System.out.println("Calificación: Reprobado");
        }

        // ---------- Operadores lógicos ----------
        boolean hasTicket = true;
        boolean isVip = false;
        if (age >= 18 && hasTicket) {
            System.out.println("Puede entrar al concierto");
        }
        if (isVip || age >= 60) {
            System.out.println("Tiene descuento");
        } else {
            System.out.println("No tiene descuento");
        }
        if (!isVip) {
            System.out.println("No es VIP");
        }

        // ---------- Comparar Strings ----------
        String role = "admin";
        if (role.equals("admin")) {
            System.out.println("Bienvenido, administrador");
        }
        if ("ADMIN".equalsIgnoreCase(role)) {
            System.out.println("equalsIgnoreCase también coincide");
        }

        // ---------- Operador ternario ----------
        // condicion ? valorSiTrue : valorSiFalse
        // Útil para asignaciones cortas; si la lógica es larga, mejor usa if.
        String status = age >= 18 ? "adulto" : "menor";
        System.out.println("Estado: " + status);

        // ---------- switch con flechas (Java 14+) ----------
        // Compara UNA variable contra varios valores exactos. No necesita break.
        int day = 3;
        switch (day) {
            case 1 -> System.out.println("Lunes");
            case 2 -> System.out.println("Martes");
            case 3 -> System.out.println("Miércoles");
            case 6, 7 -> System.out.println("Fin de semana"); // varios valores en un caso
            default -> System.out.println("Otro día");          // si ninguno coincide
        }

        // switch como EXPRESIÓN: devuelve un valor que se guarda en una variable.
        String dayType = switch (day) {
            case 6, 7 -> "descanso";
            default -> "laboral";
        };
        System.out.println("Día " + dayType);

        // ---------- switch clásico ----------
        // Sin break, después de entrar a un caso sigue ejecutando los de abajo.
        String color = "rojo";
        switch (color) {
            case "verde":
                System.out.println("Avanza");
                break;
            case "amarillo":
                System.out.println("Precaución");
                break;
            case "rojo":
                System.out.println("Alto");
                break;
            default:
                System.out.println("Color desconocido");
        }
    }
}
