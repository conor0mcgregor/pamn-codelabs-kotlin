# Codelabs iniciales de Kotlin · PAMN

Repositorio con los **primeros ejercicios de Kotlin + Jetpack Compose** de la asignatura
*40983 — Programación de Aplicaciones Móviles Nativas* (Grado en Ingeniería Informática, ULPGC).

🔗 <https://github.com/conor0mcgregor/pamn-codelabs-kotlin>

Cada ejercicio es un módulo Android independiente dentro de un mismo proyecto Gradle, de forma
que se compilan todos a la vez pero se pueden abrir y ejecutar por separado.

| # | Módulo | Codelab | Qué se practica |
|---|--------|---------|-----------------|
| 01 | `01-hola-mundo` | [Comienza a usar Android](https://developer.android.com/get-started/overview?hl=es-419) | Proyecto Android, `setContent`, estado y recomposición |
| 02 | `02-happy-birthday` | [Cómo crear tu primera App](https://developer.android.com/codelabs/basic-android-kotlin-compose-first-app?hl=es-419) | Texto, tipografía, `Card`, funciones `@Composable` y `@Preview` |
| 03 | `03-tarjeta-presentacion` | [Aspectos básicos con Compose](https://developer.android.com/courses/android-basics-compose/course?hl=es-419) | `Column`/`Row`/`Box`, modificadores, formas, iconos |
| 04 | `04-lista-tareas` | [Jetpack Compose](https://developer.android.com/courses/jetpack-compose/course?hl=es-419) | Estado con listas, `LazyColumn`, claves y animaciones |
| 05 | `05-arquitectura` | [Modern Android App Architecture](https://developer.android.com/courses/pathways/android-architecture) | MVVM, `ViewModel`, `StateFlow`, corrutinas y repositorio |

> Autor: **Oussama Ezzaim Driouch** — `oussama.ezzaim101@alu.ulpgc.es`
> Asignatura: PAMN (40983) · Curso 2026-27

---

## Contenido de cada ejercicio

### 01 · Hola Mundo — primer contacto con Compose

Formulario mínimo: se escribe un nombre y la app genera una tarjeta de saludo.

- `ComponentActivity` + `setContent { }` como punto de entrada (sin XML de layout).
- Estado local con `mutableStateOf` y delegado `by`.
- `rememberSaveable` frente a `remember`: el texto sobrevive a un giro de pantalla o a la muerte
  del proceso en segundo plano.
- `Scaffold` + `innerPadding` para respetar las barras del sistema con `enableEdgeToEdge()`.
- Teclado: `KeyboardOptions`/`KeyboardActions` para que "Intro" envíe el formulario y cierre el
  teclado (`LocalSoftwareKeyboardController`).

### 02 · Happy Birthday — la tarjeta de cumpleaños

Versión ampliada del primer *codelab* oficial de Android, que dibuja una tarjeta de cumpleaños.

- Descomposición en composables pequeños (`TarjetaCumpleanos`, textos y firma) en lugar de una
  única función gigante.
- Jerarquía tipográfica de Material 3 (`headlineLarge`, `bodyLarge`, `labelLarge`) en vez de
  tamaños en píxeles sueltos.
- `Card` con `primaryContainer` y elevación, `HorizontalDivider` y `TextAlign.Center`.
- Dos `@Preview`: uno de la tarjeta y otro envuelto en `Surface` para comprobar el fondo.

### 03 · Tarjeta de presentación — contenedores y modificadores

Tarjeta de visita completa construida solo con Compose.

- `Box` para centrar en pantalla y para el "avatar" circular generado con `CircleShape`.
- `Row` + `Column` anidados, con `Arrangement.spacedBy` y `Alignment.CenterVertically` para
  espaciar sin meter `Spacer` en todas partes.
- `Modifier` encadenado: `fillMaxWidth`, `padding`, `size`, `background`.
- Iconos vectoriales (`Icons.Filled.Email/Phone/Place`) con `contentDescription = null` porque
  el texto de al lado ya describe la información (accesibilidad).
- Iniciales calculadas con `split`, `take` y `joinToString`, un ejemplo de Kotlin idiomático
  aplicado a la UI.

### 04 · Lista de tareas — estado, listas y animación

Lista de tareas con alta, marcado como completada, borrado y barra de progreso.

- Lista inmutable dentro de `mutableStateOf`: cada cambio crea una lista nueva, nunca se muta la
  anterior. Es la clave para que Compose detecte cambios.
- `LazyColumn` con `key = { it.id }`: al borrar un elemento no se reciclan estados de filas
  equivocadas.
- `items(...)` + `item { }` para añadir un pie ("Borrar todas") dentro de la misma lista.
- `animateFloatAsState` para que el progreso se interpole en lugar de saltar.
- `TextDecoration.LineThrough` y colores del tema según el estado de cada tarea.

### 05 · Arquitectura — MVVM, estado y corrutinas

La misma idea que el ejercicio 04, pero separada en capas.

```
model/Tarea.kt                  entidad de dominio + enum Prioridad
data/TareaRepository.kt         contrato (interface) de la capa de datos
data/TareaRepositoryEnMemoria   implementación con StateFlow y latencia simulada
ui/EstadoTareas.kt              estado sellado: Cargando | Exito
ui/TareasViewModel.kt           lógica + StateFlow de solo lectura
ui/PantallaTareas.kt            UI "tonta" que recibe estado y emite eventos
```

- **Flujo unidireccional de datos**: los eventos suben (`onAgregar`, `onAlternar`, `onEliminar`),
  el estado baja. La pantalla no puede modificar el estado directamente.
- **`ViewModel`**: sobrevive a los cambios de configuración y no guarda referencias a la Activity.
- **`stateIn(WhileSubscribed(5_000))`**: comparte el flujo entre recomposiciones y mantiene la
  suscripción 5 s tras dejar de observar, evitando recargar al girar el móvil.
- **`collectAsStateWithLifecycle`**: la UI deja de recolectar cuando la app va a segundo plano.
- **`Dispatchers.Default` + `delay`** en el repositorio: simula E/S real sin bloquear el hilo
  principal; es la razón por la que existe la pantalla de carga de 700 ms.
- La interfaz `TareaRepository` permite sustituir la implementación por Room o Retrofit sin tocar
  ni el ViewModel ni la UI (principio de inversión de dependencias).

---

## Aspectos que me parecen interesantes

1. **La UI es una función del estado.** En los cinco ejercicios no se modifica ninguna vista a
   mano: se cambia el estado y Compose vuelve a llamar a los composables afectados. Entender esto
   es lo que separa "usar Compose" de "escribir XML con otro nombre".
2. **`remember` no es magia, es una ranura de memoria** asociada a la posición del composable en el
   árbol. Por eso `rememberSaveable` es necesario cuando el proceso puede morir: guarda el valor en
   el `Bundle` de la Activity.
3. **Inmutabilidad y rendimiento.** En el ejercicio 04 se reemplaza la lista completa en cada
   cambio. Parece costoso, pero permite que `LazyColumn` compare referencias y recomponga solo las
   filas afectadas gracias a las claves estables.
4. **`@Preview` acelera muchísimo el desarrollo.** Los ejercicios 02 y 05 incluyen previsualizaciones
   (incluso del estado de carga) que se ven en Android Studio sin arrancar un emulador.
5. **Separar UI y lógica tiene un premio inmediato**: en el ejercicio 05 la pantalla se puede
   previsualizar y probar con datos inventados porque no sabe de dónde vienen.
6. **Los temas se centralizan.** Cada módulo define su `ColorScheme` (claro y oscuro) en
   `ui/theme/Theme.kt`; no hay colores literales repartidos por las pantallas, así que cambiar la
   identidad visual es tocar un solo fichero.
7. **Material 3 gratuito**: usar `Scaffold`, `TopAppBar`, `FloatingActionButton` o `FilterChip` da
   comportamientos (ripple, alturas, accesibilidad) que de otro modo habría que programar.

---

## Estructura del repositorio

```
.
├── README.md
├── settings.gradle.kts        módulos incluidos
├── build.gradle.kts           versiones de AGP, Kotlin y del plugin de Compose
├── gradle.properties
├── gradlew / gradlew.bat      Gradle Wrapper (no hace falta instalar Gradle)
├── 01-hola-mundo/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/es/ulpgc/pamn/holamundo/...
│       └── res/values/...
├── 02-happy-birthday/
├── 03-tarjeta-presentacion/
├── 04-lista-tareas/
└── 05-arquitectura/
```

Cada módulo contiene su propio `src/main`, por lo que la entrega en `.zip` incluye directamente
esas carpetas `src`.

## Cómo compilar y ejecutar

Requisitos: **JDK 17 o superior** y **Android SDK 36** (Android Studio lo instala solo).

```bash
# compilar los cinco ejercicios
./gradlew assembleDebug

# compilar solo uno
./gradlew :04-lista-tareas:assembleDebug

# instalar en un emulador o móvil conectado
./gradlew :01-hola-mundo:installDebug
```

Los APK de depuración quedan en `<módulo>/build/outputs/apk/debug/`.

También se pueden abrir individualmente desde Android Studio con *File → Open* seleccionando la
carpeta del módulo (o la raíz para verlos todos).

## Versiones utilizadas

| Herramienta | Versión |
|---|---|
| Gradle | 8.13 |
| Android Gradle Plugin | 8.13.1 |
| Kotlin | 2.2.21 |
| Jetpack Compose (UI) | 1.9.2 |
| Material 3 | 1.3.0 |
| `compileSdk` / `targetSdk` | 36 |
| `minSdk` | 24 (Android 7.0) |
| Java / JVM target | 17 |

## Posibles mejoras

- Sustituir `TareaRepositoryEnMemoria` por Room para que las tareas persistan al cerrar la app.
- Añadir un estado `Error` a `EstadoTareas` y un botón de reintento con `catch` + `retry`.
- Pruebas: unitarias del ViewModel con `kotlinx-coroutines-test` y de UI con `createComposeRule`.
- Convertir la colección de ejercicios en una sola app con navegación (`Navigation Compose`).
- Añadir `GitHub Actions` para compilar en cada *push*, como se explica en el material de la
  asignatura.
