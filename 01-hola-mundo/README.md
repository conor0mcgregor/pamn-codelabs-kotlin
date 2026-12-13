# 01 · Hola Mundo

Codelab: [Comienza a usar Android](https://developer.android.com/get-started/overview?hl=es-419)

Primer proyecto del bloque. Un formulario pide el nombre y muestra una tarjeta de saludo.

**Conceptos:** `ComponentActivity` + `setContent`, `mutableStateOf`, delegado `by`,
`rememberSaveable`, `Scaffold`, `OutlinedTextField`, acciones de teclado.

**Ficheros clave**

- `src/main/java/es/ulpgc/pamn/holamundo/MainActivity.kt` — pantalla completa y `@Preview`.
- `src/main/java/es/ulpgc/pamn/holamundo/ui/theme/Theme.kt` — colores claro/oscuro.

Prueba a girar el móvil con un nombre escrito: el texto sigue ahí gracias a `rememberSaveable`.
