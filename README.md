# BibliotecaSemaphoreThread 📚

## Descripción
Simulación de una biblioteca universitaria con semáforo en Java.

La biblioteca tiene **15 salas de estudio** en total.
Al comenzar el día, el encargado pone **12 llaves** disponibles.
Se simulan **20 grupos de estudiantes** queriendo usar una sala.

## Funcionamiento
- Si hay llave disponible → el grupo toma una llave y ocupa una sala
- Si no hay llaves → el grupo espera en la fila
- Al terminar → el grupo devuelve la llave al primero de la fila

## Tecnologías
- Java
- `java.util.concurrent.Semaphore`
- Multithreading (`extends Thread`)

## Clases
| Clase | Descripción |
|-------|-------------|
| `Biblioteca.java` | Clase principal, lanza los 20 hilos |
| `GrupoEstudiantes.java` | Hilo que representa cada grupo |

## Conceptos clave
- `Semaphore(12, true)` — 12 permisos, modo **fair** (orden de llegada)
- `acquire()` — toma una llave (espera si no hay)
- `release()` — devuelve la llave al salir
