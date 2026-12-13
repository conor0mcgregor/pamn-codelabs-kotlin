# 05 · Arquitectura (MVVM)

Codelab: [Modern Android App Architecture](https://developer.android.com/courses/pathways/android-architecture)

Lista de tareas sobre las mismas ideas del ejercicio 04, ahora repartida en capas.

**Conceptos:** `ViewModel`, `StateFlow`, `stateIn(WhileSubscribed)`, flujo unidireccional de
datos, corrutinas y `Dispatchers.Default`, `collectAsStateWithLifecycle`, estado sellado
(`Cargando`/`Exito`), inversión de dependencias con una interfaz de repositorio.

**Capas**

| Paquete | Responsabilidad |
|---|---|
| `model` | Entidad `Tarea` y enum `Prioridad`, sin dependencias de Android |
| `data` | `TareaRepository` (contrato) e implementación en memoria |
| `ui` | `EstadoTareas`, `TareasViewModel` y `PantallaTareas` |

**Ficheros clave**

- `.../ui/TareasViewModel.kt` — expone un `StateFlow<EstadoTareas>` de solo lectura.
- `.../data/TareaRepositoryEnMemoria.kt` — `StateFlow` + `delay` para simular E/S.
- `.../ui/PantallaTareas.kt` — UI sin lógica, con dos `@Preview` (datos y carga).

Gira el móvil mientras la lista está cargada: el estado no se pierde porque vive en el ViewModel.
