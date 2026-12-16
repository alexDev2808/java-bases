# Bases de Java

Notas y ejemplos de lo que llevo aprendido de Java. Cada concepto tiene su propia clase en `src/main/java/` y todas se ejecutan desde `Main`.

> Proyecto con **Java 26** (Maven). Para ejecutar todo: correr `Main` desde IntelliJ.

## Índice

1. [La clase Main](#1-la-clase-main) — `Main.java`
2. [Imprimir en consola](#2-imprimir-en-consola) — `HelloWorld.java`
3. [Variables, var y constantes](#3-variables-var-y-constantes) — `Variables.java`
4. [Tipos primitivos](#4-tipos-primitivos) — `TiposPrimitivos.java`
5. [Conversión de tipos (casting)](#5-conversión-de-tipos-casting) — `ConversionTipos.java`
6. [La clase Math](#6-la-clase-math) — `OperacionesMath.java`
7. [Arreglos](#7-arreglos) — `Arreglos.java`
8. [Entrada de datos con Scanner](#8-entrada-de-datos-con-scanner) — `Entradas.java`
9. [Condicionales](#9-condicionales) — `Condicionales.java`
10. [Ciclos](#10-ciclos) — `Ciclos.java`
11. [Recorrer arreglos](#11-recorrer-arreglos) — `Ciclos.java`
12. [For-each: cuándo conviene usarlo](#12-for-each-cuándo-conviene-usarlo) — `Ciclos.java`
13. [ArrayList](#13-arraylist) — `Listas.java`
14. [Clase de utilidades Consola](#14-clase-de-utilidades-consola) — `Consola.java`

---

## 1. La clase Main

Cuando ejecutas un programa, la JVM (la máquina virtual de Java) busca un método llamado exactamente **`main`** y ejecuta lo que tenga dentro, de arriba hacia abajo. Cuando `main` termina, el programa termina.

**¿Por qué es importante tener una clase Main?**

- Sin un método `main` una clase **no se puede ejecutar**: solo la pueden usar otras clases.
- Tener una clase dedicada a arrancar el programa mantiene el orden: cada concepto vive en su clase y `Main` solo decide **qué** se ejecuta y **en qué orden**. Es el "director de orquesta".
- Cuando el proyecto crece, cualquiera sabe dónde empieza todo.

```java
public class Main {
    static void main() {
        // NombreClase.metodo();  -> no se crean objetos porque los métodos son static
        HelloWorld.ejecutar();
        Variables.ejecutar();
        Entradas.ejecutar(); // al final, porque espera a que el usuario escriba
    }
}
```

**Formas válidas de escribir main:**

| Forma | Cuándo |
|---|---|
| `public static void main(String[] args)` | La clásica, funciona en todas las versiones |
| `static void main()` | Simplificada, desde Java 25 |

- **`static`**: el método pertenece a la clase, no a un objeto; la JVM lo llama sin hacer `new Main()`.
- **`void`**: no devuelve ningún valor.
- **`String[] args`**: argumentos desde la terminal (`java Main hola mundo` → `args = {"hola", "mundo"}`).
- Cualquier clase puede tener su propio `main`, pero lo normal es que la aplicación tenga **un solo punto de entrada**.

---

## 2. Imprimir en consola

```java
System.out.println("Hola Java!");          // imprime y salta de línea
System.out.print("Sin salto de línea... "); // imprime y se queda en la misma línea
```

- Todo el código vive dentro de una **clase**.
- Una clase `public` debe llamarse **igual que su archivo** (`HelloWorld` → `HelloWorld.java`).
- Cada instrucción termina con **`;`**.
- Los textos van entre **comillas dobles** `"..."`.
- Java **distingue mayúsculas**: `system.out.println` es un error.

---

## 3. Variables, var y constantes

Una variable tiene **tipo, nombre y valor**: `tipo nombre = valor;`

```java
String username = "admin";
int age = 25;
username = "jtenorio";          // se puede reasignar (mismo tipo)

var surname = "Hernandez";      // Java deduce: String
var temperature = 20;           // Java deduce: int

final int SPEED_LIMIT = 220;    // constante
// SPEED_LIMIT = 300;           // error de compilación
```

**Consideraciones:**

- Java es de **tipado estático**: el tipo de una variable nunca cambia.
- Una variable local debe tener valor **antes de usarse**.
- Nombres en **camelCase** (`userName`). No pueden empezar con número ni ser palabras reservadas.
- **Alcance (scope)**: la variable solo existe dentro del bloque `{ }` donde se declaró.
- **`var`**:
  - Solo en variables locales (dentro de un método).
  - Hay que darle valor al declararla: `var x;` no compila.
  - El tipo queda fijo después de deducirse.
- **`final`**: no se puede reasignar. Por convención las constantes van en `MAYUSCULAS_CON_GUION_BAJO`.

---

## 4. Tipos primitivos

| Tipo | Tamaño | Rango / uso | Ejemplo |
|---|---|---|---|
| `byte` | 8 bits | -128 a 127 | `byte b = 127;` |
| `short` | 16 bits | -32,768 a 32,767 | `short s = 3000;` |
| `int` | 32 bits | aprox. ±2,100 millones | `int i = 25;` |
| `long` | 64 bits | enteros muy grandes (lleva `L`) | `long l = 8_000_000_000L;` |
| `float` | 32 bits | decimales, ~7 dígitos (lleva `f`) | `float f = 9.5f;` |
| `double` | 64 bits | decimales, ~15 dígitos (el más usado) | `double d = 19.99;` |
| `char` | 16 bits | **un** carácter, comillas simples | `char c = 'M';` |
| `boolean` | — | `true` o `false` | `boolean ok = 9.5f >= 9.2f;` |

**Consideraciones:**

- `String` **no es primitivo**, es una clase (por eso empieza con mayúscula).
- Un decimal escrito tal cual (`9.5`) es `double`; para `float` necesita `f`.
- Un entero escrito tal cual es `int`; si pasa de ~2,100 millones necesita `L`.
- El guion bajo en números solo ayuda a leer: `8_000_000_000L`.
- **Overflow**: si pasas el límite el valor "da la vuelta" sin avisar (`127 + 1` en un `byte` → `-128`).
- Los decimales **no son exactos**: `0.1 + 0.2` da `0.30000000000000004`. Para dinero se usa `BigDecimal`.
- `'M'` (char) ≠ `"M"` (String).
- Comparadores que dan `boolean`: `>`, `<`, `>=`, `<=`, `==`, `!=`.

---

## 5. Conversión de tipos (casting)

**Implícita (widening):** de un tipo pequeño a uno grande. Java la hace sola porque no se pierde nada.

```
byte → short → int → long → float → double
```

```java
int speed = 90;
double numDollars = speed;     // 90.0 (automático)
```

**Explícita (narrowing):** de un tipo grande a uno pequeño. Hay que escribir el tipo entre paréntesis porque se puede perder información.

```java
double average = 7.9;
int truncated = (int) average; // 7 -> corta los decimales, NO redondea
```

**Consideraciones:**

- `(int) 7.9` da `7`: el casting **corta**, no redondea.
- Si el valor no cabe, el resultado es incorrecto: `(byte) 200` → `-56`.
- **División entera**: `7 / 2` da `3`. Para `3.5`, al menos uno debe ser decimal: `7 / 2.0` o `(double) 7 / 2`.
- Texto a número **no es casting**:

```java
int n = Integer.parseInt("25");        // 25
double d = Double.parseDouble("9.5");  // 9.5
```

---

## 6. La clase Math

`Math` está en `java.lang` (no se importa) y sus métodos son `static`: se usan directo, `Math.metodo(...)`.

```java
Math.pow(2, 3);        // 8.0  (potencia, siempre devuelve double)
Math.sqrt(16);         // 4.0  (raíz cuadrada)
Math.max(10, 20);      // 20
Math.min(10, 20);      // 10
Math.abs(-5);          // 5    (valor absoluto)
Math.round(7.8);       // 8    (redondea al más cercano)
Math.ceil(7.1);        // 8.0  (redondea hacia arriba)
Math.floor(7.9);       // 7.0  (redondea hacia abajo)
Math.random();         // double entre 0.0 (incluido) y 1.0 (excluido)
```

**Consideraciones:**

- `Math.pow` siempre devuelve `double`, aunque uses enteros.
- Entero aleatorio entre `0` y `N`:

```java
int aleatorio = (int) (Math.random() * (N + 1));
```

- `(int) 7.8` → `7` (corta) vs. `Math.round(7.8)` → `8` (redondea).
- `Math.round` con un `double` devuelve `long`.

---

## 7. Arreglos

Guardan **varios valores del mismo tipo** en una sola variable.

```java
import java.util.Arrays;

int[] numbers = {13, 51, 51, 15, 562, 2};   // con valores
double[] numDoubles = new double[3];         // solo tamaño -> [0.0, 0.0, 0.0]

numbers[3];                       // 15 (el CUARTO elemento, índice empieza en 0)
numDoubles[0] = 4.5;              // modificar
numbers.length;                   // 6
numbers[numbers.length - 1];      // 2 (último elemento)

System.out.println(Arrays.toString(numbers)); // [13, 51, 51, 15, 562, 2]
```

**Consideraciones:**

- El **tamaño es fijo**: no puede crecer ni encogerse (para eso existe `ArrayList`).
- Los índices van de `0` a `length - 1`.
- Un índice que no existe (`numbers[6]`) lanza **`ArrayIndexOutOfBoundsException`**.
- `length` en arreglos es **propiedad** (sin paréntesis); en `String` es **método**: `"hola".length()`.
- Valores por defecto al crear solo con tamaño: `0` en números, `false` en `boolean`, `null` en `String` u objetos.
- Imprimir el arreglo directo muestra algo como `[I@1b6d3586` (su dirección en memoria); usa `Arrays.toString(...)`.

---

## 8. Entrada de datos con Scanner

```java
import java.util.Scanner;

Scanner sc = new Scanner(System.in);

System.out.print("¿Cómo te llamas? ");
String name = sc.nextLine();

System.out.print("¿Cuántos años tienes? ");
int age = sc.nextInt();
sc.nextLine(); // limpia el Enter que dejó nextInt()

System.out.println("Hola " + name + ", tienes " + age + " años");
```

| Método | Lee |
|---|---|
| `nextLine()` | La línea completa (con espacios) |
| `next()` | Una sola palabra (hasta el primer espacio) |
| `nextInt()` | Un entero |
| `nextDouble()` | Un decimal |

**Consideraciones:**

- El programa **se detiene** en cada lectura hasta que el usuario presiona Enter.
- Si el usuario escribe algo que no es número en `nextInt()`, se lanza **`InputMismatchException`**.
- **Trampa común:** `nextInt()` deja el Enter pendiente; el siguiente `nextLine()` devuelve `""`. Solución: un `nextLine()` extra después de `nextInt()`.
- Usa **un solo `Scanner`** sobre `System.in` en todo el programa. Si haces `sc.close()` también se cierra `System.in` y ya no podrás leer más.
- Muestra un mensaje antes de leer para que el usuario sepa qué escribir.
- El operador `+` une (concatena) textos con variables.

---

## 9. Condicionales

Ejecutan un bloque **solo si** se cumple una condición (`boolean`).

| Operador | Significado | Ejemplo |
|---|---|---|
| `==` `!=` `>` `<` `>=` `<=` | Comparación | `age >= 18` |
| `&&` | Y: ambas `true` | `age >= 18 && hasTicket` |
| `\|\|` | O: al menos una `true` | `isVip \|\| age >= 60` |
| `!` | NO: invierte | `!isVip` |

```java
// if / else if / else -> entra solo al PRIMERO que se cumpla
if (grade >= 9) {
    System.out.println("Excelente");
} else if (grade >= 8) {
    System.out.println("Muy bien");
} else {
    System.out.println("Reprobado");
}

// Comparar Strings
role.equals("admin");             // true si el texto es igual
"ADMIN".equalsIgnoreCase(role);   // ignora mayúsculas

// Ternario: condicion ? siTrue : siFalse
String status = age >= 18 ? "adulto" : "menor";

// switch con flechas (no necesita break)
switch (day) {
    case 1 -> System.out.println("Lunes");
    case 6, 7 -> System.out.println("Fin de semana");
    default -> System.out.println("Otro día");
}

// switch como expresión (devuelve un valor)
String dayType = switch (day) {
    case 6, 7 -> "descanso";
    default -> "laboral";
};

// switch clásico (con break, o "se cae" al siguiente caso)
switch (color) {
    case "rojo":
        System.out.println("Alto");
        break;
    default:
        System.out.println("Color desconocido");
}
```

**Consideraciones:**

- `=` asigna, `==` compara.
- Strings se comparan con **`.equals()`**, nunca con `==` (`==` compara si son el mismo objeto en memoria).
- `&&` y `||` son de **cortocircuito**: si la primera condición ya decide el resultado, la segunda no se evalúa.
- En `if / else if` el **orden importa**: solo se ejecuta el primer bloque que se cumpla.
- Usa siempre llaves `{ }`, aunque sea una sola línea.
- En el `switch` clásico, sin `break` se ejecutan también los casos de abajo.
- El ternario es para asignaciones cortas; si la lógica es larga, usa `if`.

---

## 10. Ciclos

| Ciclo | Cuándo usarlo |
|---|---|
| `for` | Sabes cuántas veces repetir o necesitas el índice |
| `while` | Repetir **mientras** algo sea `true` (puede no ejecutarse nunca) |
| `do-while` | Como `while`, pero se ejecuta **al menos una vez** |
| for-each | Leer todos los elementos de un arreglo |

```java
// for (inicio; condición; actualización)
for (int i = 1; i <= 5; i++) { ... }        // 1 2 3 4 5
for (int i = 10; i >= 0; i -= 2) { ... }    // 10 8 6 4 2 0

// while
int count = 3;
while (count > 0) {
    count--;              // sin esto: ciclo infinito
}

// do-while
do {
    attempts++;
} while (attempts < 5);

// break y continue
for (int i = 1; i <= 20; i++) {
    if (i % 2 == 0) continue;  // salta a la siguiente vuelta
    if (i > 9) break;          // sale del ciclo
}

// Ciclos anidados
for (int row = 1; row <= 3; row++) {
    for (int col = 1; col <= 3; col++) {
        System.out.print(row * col + "\t");
    }
    System.out.println();
}
```

**Consideraciones:**

- **Ciclo infinito**: si la condición nunca se vuelve `false`, el programa no termina. En un `while`, algo debe cambiar dentro.
- `break` sale del ciclo; `continue` salta a la siguiente vuelta.
- La variable declarada en el `for` (`i`) no existe fuera del ciclo.
- `i++` = `i = i + 1`; `i += 2` = `i = i + 2`.
- `%` es el residuo: un número es par si `n % 2 == 0`.

---

## 11. Recorrer arreglos

```java
String[] names = {"Alex", "Fer", "Isa"};
int[] numbers = {13, 51, 51, 15, 562, 2};

// for con índice (posición, al revés o para modificar)
for (int i = 0; i < names.length; i++) {
    System.out.println(i + ": " + names[i]);
}

// for-each (solo leer)
for (String name : names) {
    System.out.println(name);
}

// Al revés
for (int i = names.length - 1; i >= 0; i--) { ... }

// Suma y promedio (acumulador)
int sum = 0;
for (int number : numbers) {
    sum += number;
}
double average = (double) sum / numbers.length;

// Buscar el mayor
int max = numbers[0];
for (int number : numbers) {
    if (number > max) max = number;
}

// Buscar un elemento y detenerse
int foundAt = -1;                 // -1 = no encontrado
for (int i = 0; i < names.length; i++) {
    if (names[i].equals("Fer")) {
        foundAt = i;
        break;
    }
}

// Modificar elementos (requiere índice)
for (int i = 0; i < numbers.length; i++) {
    numbers[i] = numbers[i] * 2;
}

// Contar los que cumplen una condición
int evens = 0;
for (int number : numbers) {
    if (number % 2 == 0) evens++;
}
```

**Consideraciones:**

- Usa `i < arreglo.length`, **no** `i <= arreglo.length` (error "por uno" → `ArrayIndexOutOfBoundsException`).
- En un for-each la variable es una **copia**: modificarla no cambia el arreglo. Para modificar usa índice.
- Para un promedio con decimales convierte a `double` antes de dividir.

---

## 12. For-each: cuándo conviene usarlo

```java
for (Tipo variable : arreglo) { ... }   // "por cada variable EN arreglo"
```

En cada vuelta la variable toma el siguiente elemento, del primero al último. No hay índice, condición ni `i++`.

| ✅ Conviene for-each | ❌ Mejor for con índice |
|---|---|
| Solo **leer** cada elemento | **Modificar** los elementos |
| Recorrer **todos**, del primero al último | Recorrer **al revés** o saltando (de 2 en 2) |
| No importa la **posición** | Necesitas la **posición** del elemento |
| Imprimir, sumar, filtrar, buscar, contar | Recorrer solo una **parte** del arreglo |
| | Comparar con el **siguiente** o el anterior |
| | Recorrer **dos arreglos en paralelo** |

**Ventajas:** más corto, más legible y sin errores de índice.

```java
// Leer
for (String fruit : fruits) {
    System.out.println(fruit);
}

// Con var
for (var price : prices) { ... }

// Acumular
double total = 0;
for (double price : prices) {
    total += price;
}

// Filtrar
for (int age : ages) {
    if (age >= 18) System.out.print(age + " ");
}

// ¿Existe alguno? (con break)
boolean hasMinor = false;
for (int age : ages) {
    if (age < 18) {
        hasMinor = true;
        break;
    }
}

// Letras de un String
for (char letter : word.toCharArray()) { ... }

// Matriz (arreglo de arreglos)
int[][] matrix = {{1, 2, 3}, {4, 5, 6}};
for (int[] row : matrix) {
    for (int value : row) {
        System.out.print(value + "\t");
    }
    System.out.println();
}
```

**Error común: intentar modificar con for-each**

```java
int[] scores = {1, 2, 3};
for (int score : scores) {
    score = score * 10;          // solo cambia la COPIA
}
// scores sigue siendo [1, 2, 3]

for (int i = 0; i < scores.length; i++) {
    scores[i] = scores[i] * 10;  // correcto -> [10, 20, 30]
}
```

**Casos que necesitan índice**

```java
// Dos arreglos en paralelo
for (int i = 0; i < students.length; i++) {
    System.out.println(students[i] + " sacó " + grades[i]);
}

// Comparar con el siguiente (ojo: length - 1)
for (int i = 0; i < temps.length - 1; i++) {
    if (temps[i + 1] > temps[i]) { ... }
}
```

**Consideraciones:**

- El tipo de la variable debe coincidir con el del arreglo (`int[]` → `int`); también puedes usar `var`.
- La variable es una **copia**: asignarle algo no cambia el arreglo.
- Sí admite `break` y `continue`.
- Funciona con arreglos y colecciones (`ArrayList`, etc.).
- Si el arreglo es `null` lanza `NullPointerException`; si está vacío, simplemente no entra.

---

## 13. ArrayList

Como un arreglo, pero su tamaño **crece y se encoge** solo. Está en `java.util`.

| | Arreglo | ArrayList |
|---|---|---|
| Tamaño | Fijo | Dinámico |
| Crear | `int[] a = new int[3];` | `List<Integer> l = new ArrayList<>();` |
| Leer | `a[0]` | `l.get(0)` |
| Cambiar | `a[0] = 5;` | `l.set(0, 5);` |
| Tamaño | `a.length` | `l.size()` |
| Imprimir | `Arrays.toString(a)` | `System.out.println(l)` |
| Tipos | Primitivos y objetos | Solo objetos (`Integer`, no `int`) |

**¿Cuál usar?** Arreglo si el tamaño es fijo y conocido; ArrayList si no sabes cuántos elementos habrá o van a cambiar.

```java
import java.util.ArrayList;
import java.util.List;

List<String> names = new ArrayList<>();

// Agregar
names.add("Alex");              // al final
names.add(1, "Elliot");         // en la posición 1 (recorre los demás)

// Leer / cambiar
names.get(0);                   // "Alex"
names.set(0, "Alexis");         // reemplaza
names.size();                   // cantidad de elementos

// Buscar
names.contains("Fer");          // true / false
names.indexOf("Isa");           // posición, o -1 si no está
names.isEmpty();                // true si no tiene elementos

// Eliminar
names.remove("Elliot");         // por valor
names.remove(0);                // por posición
names.clear();                  // vacía la lista

// Agregar varios / copiar
names.addAll(List.of("blanco", "gris"));
List<String> copy = new ArrayList<>(names);
```

**Recorrer**

```java
for (String name : names) { ... }                 // for-each (leer)

for (int i = 0; i < names.size(); i++) {          // con índice
    names.get(i);
}

names.forEach(name -> System.out.println(name));  // forEach con lambda
```

**Números: clases envoltorio (wrapper)**

| Primitivo | Envoltorio |
|---|---|
| `int` | `Integer` |
| `double` | `Double` |
| `char` | `Character` |
| `boolean` | `Boolean` |

```java
List<Integer> numbers = new ArrayList<>();   // Integer, NO int
numbers.add(30);                             // autoboxing: int -> Integer
int first = numbers.get(0);                  // unboxing:   Integer -> int

// ⚠️ Trampa de remove con Integer
numbers.remove(1);                   // quita la POSICIÓN 1
numbers.remove(Integer.valueOf(1));  // quita el VALOR 1
```

**Ordenar**

```java
import java.util.Collections;

Collections.sort(scores);                 // menor a mayor
scores.sort(Collections.reverseOrder());  // mayor a menor
Collections.max(scores);
Collections.min(scores);
```

**Eliminar mientras se recorre**

```java
// ❌ ConcurrentModificationException
for (int score : scores) {
    if (score < 30) scores.remove(score);
}

// ✅ removeIf con una condición (lambda)
scores.removeIf(score -> score < 30);
```

**Listas inmutables y conversiones**

```java
List<String> days = List.of("Lunes", "Martes");   // inmutable
// days.add("Jueves");  -> UnsupportedOperationException

List<String> colors = new ArrayList<>(Arrays.asList(colorsArray)); // arreglo -> lista
String[] array = colors.toArray(new String[0]);                    // lista -> arreglo
new ArrayList<>(List.of(50, 10, 40));                              // lista modificable con valores
```

**Consideraciones:**

- El tipo va entre `< >` (genérico). A la derecha se deja vacío: `new ArrayList<>()` (operador diamante).
- **No acepta primitivos**: usa `Integer`, `Double`, etc. Java convierte solo (autoboxing/unboxing).
- Se declara como `List<String> x = new ArrayList<>();`: `List` es la interfaz (qué hace), `ArrayList` la implementación (cómo lo hace).
- Índices desde `0`; uno inválido lanza `IndexOutOfBoundsException`.
- `contains`, `indexOf` y `remove(objeto)` comparan con `.equals()`.
- No elimines dentro de un for-each: usa `removeIf`.
- `List.of(...)` es **inmutable**; envuélvela en `new ArrayList<>(...)` si necesitas modificarla.

---

## 14. Clase de utilidades Consola

Agrupa métodos de apoyo que usan varias clases, para que no dependan de `Main`.

```java
public class Consola {
    static void titulo(String texto) {
        System.out.println();
        System.out.println("===== " + texto + " =====");
    }
}

// Desde cualquier clase del mismo paquete:
Consola.titulo("Ciclos");
```

**¿Por qué se puede usar desde otras clases?**

1. Es **`static`**: pertenece a la clase, se llama con `Consola.titulo(...)` sin hacer `new Consola()` (igual que `Math.max`).
2. Tiene acceso **por defecto** (sin modificador): lo ven todas las clases del **mismo paquete**. Todas las clases de este proyecto están en el paquete por defecto (no tienen línea `package`), por eso tampoco necesitan `import`.

| Modificador | ¿Quién puede usarlo? |
|---|---|
| `public` | Cualquier clase, de cualquier paquete |
| *(ninguno)* | Solo clases del mismo paquete |
| `protected` | Mismo paquete y subclases (herencia) |
| `private` | Solo la propia clase |
