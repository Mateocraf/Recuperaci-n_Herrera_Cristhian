# Recuperación de Fundamentos de Programación

**Estudiante:** Cristhian Herrera  
**Carrera:** Tecnologías de la Información, primer semestre  
**Asignatura:** Fundamentos de Programación B · NRC 37712  
**Docente:** Ing. Esteban Gonzabay Jimenez.
**Universidad:** Universidad de las Fuerzas Armadas ESPE, Sede Santo Domingo

## Descripción
El programa usa métodos `public static`, un menú con `switch` y un ciclo `do-while` que se repite hasta elegir **Salir**. La lectura de datos se realiza con `Scanner`. El programa vuelve a solicitar los datos cuando están fuera del rango permitido, como una nota superior a 20 o un día que el mes ingresado no tiene.


### 1. ¿Qué es un paquete en Java y por qué se agrupan las clases en paquetes?
Un paquete es una forma de agrupar clases relacionadas dentro de un programa.
Los programadores lo usan para organizar el código y encontrar las clases con mayor facilidad.
También permite evitar conflictos entre clases con el mismo nombre y controlar cuáles se pueden usar desde otros paquetes.



### 2. ¿Cuál es la diferencia entre la biblioteca estándar de Java y un paquete propio?
La biblioteca estándar incluye clases que ya vienen con Java. Por ejemplo, en el código base se utiliza Arrays.sort para ordenar las notas.
Un paquete propio agrupa las clases que se crean para un proyecto.
En esta actividad, el paquete bibliotecas contiene clases como Matematicas y Estadistica.




### 3. ¿Por qué `Math` y `String` se usan sin `import`, mientras que `Arrays`, `Random` y `LocalDate` llevan importación en el código base?
Math y String pertenecen a java.lang, un paquete que Java importa automáticamente.
Arrays y Random pertenecen a java.util, mientras que LocalDate pertenece a java.time.
En el código base se agregan esas importaciones para poder usar los nombres cortos de las clases.


### 4. ¿Qué significa `public static` y por qué se puede llamar a `Matematicas.sumar(2, 3)` directamente?
public permite que otras clases puedan llamar al método.
static indica que el método pertenece a la clase, por lo que se puede usar sin crear un objeto.
Por eso App puede escribir Matematicas.sumar(2, 3) y obtener 5.0 como resultado.
