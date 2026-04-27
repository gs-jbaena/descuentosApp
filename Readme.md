![img.png](img.png)




# 📱 Descuentos App - Pantalla de Detalle

Pantalla desarrollada en **Kotlin + Jetpack Compose** como parte del taller de la asignatura **Desarrollo de Aplicaciones Móviles**.

Esta implementación corresponde a la **PantallaDetalle**, encargada de mostrar toda la información de un descuento seleccionado desde la pantalla principal.

---

## 🚀 Tecnologías utilizadas

* Kotlin
* Jetpack Compose
* Material 3
* Navigation Compose
* Coroutines
* Android SDK 24+

---

## 🎯 Objetivo del ejercicio

Construir una pantalla moderna y funcional que permita visualizar:

* Información completa del producto
* Porcentaje de descuento
* Precio original
* Valor ahorrado
* Precio final
* Tiempo restante de la oferta
* Acción para agregar al carrito

---

## 🧩 Funcionalidades implementadas

### ✅ Navegación con argumentos

La pantalla recibe un parámetro `idDescuento: Int` desde Navigation Compose.

```kotlin
navController.navigate("detalle/${descuento.id}")
```

Luego se consulta el producto correspondiente usando:

```kotlin
firstOrNull { it.id == idDescuento }
```

---

### ✅ Manejo de estado con Compose

Se implementaron estados usando:

```kotlin
remember { }
mutableStateOf()
mutableIntStateOf()
```

Estados usados:

* Producto agregado al carrito
* Cantidad de veces agregado
* SnackbarHostState

---

### ✅ Snackbar con corrutinas

Cuando el usuario toca el botón flotante:

* Se incrementa contador
* Se muestra Snackbar
* Se actualiza texto del botón

```kotlin
scope.launch {
    snackbarHostState.showSnackbar("Producto agregado")
}
```

---

### ✅ Diseño moderno Material 3

La pantalla usa:

* `Scaffold`
* `TopAppBar`
* `ExtendedFloatingActionButton`
* `ElevatedCard`
* `OutlinedCard`

---

### ✅ Cabecera visual avanzada

Incluye:

* Fondo degradado vertical
* Emoji representativo
* Categoría del producto
* Badge circular con porcentaje OFF

Usando:

```kotlin
Brush.verticalGradient(...)
```

---

### ✅ Scroll vertical

Toda la pantalla permite desplazamiento usando:

```kotlin
verticalScroll(rememberScrollState())
```

---

### ✅ Composable reutilizable

Se creó:

```kotlin
FilaPrecio()
```

Con parámetros por defecto:

* tachado
* negrita
* colorValor

Esto permite reutilizar filas de precios fácilmente.

---

## 📁 Estructura del proyecto

```bash
app/
└── src/main/java/com/ejemplo/descuentosapp/
    ├── data/
    │   └── RepositorioDescuentos.kt
    │
    ├── model/
    │   └── Descuento.kt
    │
    ├── pantallas/
    │   ├── PantallaInicio.kt
    │   └── PantallaDetalle.kt
    │
    ├── navegacion/
    │   └── AppNavegacion.kt
    │
    └── MainActivity.kt
```

---

## 📷 Pantalla implementada

Incluye:

* AppBar con botón volver y compartir
* Información del producto
* Tarjeta de precios
* Tarjeta de tiempo restante
* FAB Agregar al carrito

---

## 🧠 Conceptos evaluados cubiertos

| Concepto                     | Implementado |
| ---------------------------- | ------------ |
| Navegación con argumentos    | ✅            |
| firstOrNull                  | ✅            |
| when con nullables           | ✅            |
| SnackbarHostState            | ✅            |
| rememberCoroutineScope       | ✅            |
| mutableIntStateOf            | ✅            |
| Brush.verticalGradient       | ✅            |
| verticalScroll               | ✅            |
| ExtendedFloatingActionButton | ✅            |
| Parámetros por defecto       | ✅            |

---

## ▶️ Cómo ejecutar

1. Abrir proyecto en Android Studio
2. Sincronizar Gradle
3. Ejecutar en emulador o dispositivo físico
4. Ir a PantallaInicio
5. Seleccionar un descuento

---

## 📌 Requisitos

* Android Studio Hedgehog o superior
* Kotlin 1.9+
* JDK 17
* Compile SDK recomendado 34

---

## 👨‍💻 Autor

Desarrollado para fines académicos en la materia:

**Desarrollo de Aplicaciones Móviles**

---

## ⭐ Resultado

Pantalla moderna, funcional y completamente desarrollada en **Jetpack Compose**, aplicando buenas prácticas actuales de Android.
