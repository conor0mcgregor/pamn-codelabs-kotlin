# 03 · Tarjeta de presentación

Codelab: [Aspectos básicos con Compose](https://developer.android.com/courses/android-basics-compose/course?hl=es-419)

Tarjeta de visita con avatar de iniciales, datos de contacto y etiquetas.

**Conceptos:** `Column`, `Row`, `Box`, `Modifier` encadenado, `CircleShape`,
`RoundedCornerShape`, `Surface`, `Card`, iconos vectoriales, `Arrangement.spacedBy`.

**Ficheros clave**

- `src/main/java/es/ulpgc/pamn/tarjetapresentacion/MainActivity.kt`
  - `TarjetaPresentacion(...)` recibe todos los datos por parámetro.
  - `FilaContacto` y `Chip` son composables privados que se reutilizan en la tarjeta.

Las iniciales del avatar se calculan con Kotlin puro (`split`, `take`, `joinToString`).
