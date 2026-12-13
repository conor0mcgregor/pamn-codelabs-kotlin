# 04 · Lista de tareas

Codelab: [Jetpack Compose](https://developer.android.com/courses/jetpack-compose/course?hl=es-419)

Lista de tareas con añadir, completar, eliminar, progreso animado y "borrar todas".

**Conceptos:** estado con listas inmutables, `mutableStateOf`, `LazyColumn` con `key`,
`items`/`item`, `animateFloatAsState`, `Checkbox`, `LinearProgressIndicator`, `TextDecoration`.

**Ficheros clave**

- `src/main/java/es/ulpgc/pamn/listatareas/model/Tarea.kt` — `data class` inmutable.
- `src/main/java/es/ulpgc/pamn/listatareas/MainActivity.kt` — pantalla y `FilaTarea`.

El estado vive todavía en la pantalla: al girar el móvil se pierde. Es intencionado, para que el
ejercicio 05 muestre la solución con un `ViewModel`.
