<img width="270" height="600" alt="image" src="https://github.com/user-attachments/assets/6052ad8f-c6f3-463f-bbd8-1916d0f18f4b" />

-----------
Descripción
-----------
`dictionary` es una aplicación Android escrita en Kotlin que muestra resultados de un diccionario en pantalla usando Jetpack Compose. Consulta la API pública en https://api.dictionaryapi.dev/ para obtener definiciones, fonéticas y significados de palabras y las despliega en una lista.

Características principales
- Interfaz construida con Jetpack Compose (Material 3)
- Arquitectura MVVM: View + ViewModel + Repository
- Consumo de API REST usando Retrofit y kotlinx.serialization
- Manejo de estado con StateFlow y coroutines

Estructura de carpetas (resumen)
--------------------------------
Raíz del proyecto:

```
ghviewer/
├─ app/
│  ├─ build.gradle.kts
│  ├─ src/
│  │  ├─ main/
│  │  │  ├─ java/com/prd/ghviewer/
│  │  │  │  ├─ DictViewerApplication.kt
│  │  │  │  ├─ data/
│  │  │  │  │  ├─ AppContainer.kt
│  │  │  │  │  ├─ model/DictionaryData.kt
│  │  │  │  │  └─ network/DictApiService.kt
│  │  │  │  │  └─ repo/NetworkDictRepository.kt
│  │  │  │  ├─ ui/
│  │  │  │  │  ├─ DictViewerApp.kt
│  │  │  │  │  └─ screens/
│  │  │  │  │     ├─ DictListScreen.kt
│  │  │  │  │     └─ DictViewModel.kt
│  │  │  └─ res/
│  │  └─ AndroidManifest.xml
├─ gradle/
├─ gradlew
├─ settings.gradle.kts
└─ gradle.properties
```

Nota: la estructura mostrada es un resumen con los archivos principales del módulo `app`. Para ver la estructura completa comprueba el árbol de carpetas del repositorio.

Arquitectura: MVVM aplicada
--------------------------
El proyecto sigue el patrón MVVM (Model-View-ViewModel):

- Model: las clases de datos serializables en `app/src/main/java/com/prd/ghviewer/data/model/`, por ejemplo `DictionaryData.kt`.
- View: componentes de la UI hechos con Jetpack Compose en `app/src/main/java/com/prd/ghviewer/ui/` (por ejemplo `DictViewerApp.kt`, `DictListScreen.kt`).
- ViewModel: `DictViewModel` en `app/src/main/java/com/prd/ghviewer/ui/screens/DictViewModel.kt` expone StateFlow para la UI y realiza llamadas a la capa de datos.
- Repository / Data layer: `DictRepository` y su implementación `NetworkDictRepository` (en `data/repo`) encapsulan el acceso a la API a través de `DictApiService` (Retrofit).
- Inyección ligera: `DictViewerApplication` crea un `DefaultAppContainer` que construye el `Retrofit` y el `dictRepository`. El `ViewModel` obtiene el repo desde el `AppContainer` a través de su `Factory`.

Flujo general
------------
1. El usuario introduce una palabra en la UI (Compose) y pulsa Buscar.
2. `DictViewModel` valida la entrada y llama a `dictRepository.getResults(word)`.
3. `NetworkDictRepository` usa `DictApiService` (Retrofit) para obtener los datos JSON de la API del diccionario.
4. Los datos serializados (`DictionaryData`) se exponen como `DictState.Success` y la UI los muestra en `DictListScreen`.

Dependencias y librerías principales
-----------------------------------
Las dependencias están definidas en `app/build.gradle.kts` y en `gradle/libs.versions.toml`. Las más relevantes son:

- Kotlin / Gradle
  - Kotlin (plugin compose)
- Jetpack Compose
  - androidx.activity:activity-compose
  - androidx.compose.ui (ui, ui-graphics, ui-tooling-preview, ui-tooling)
  - androidx.compose.material3 (Material 3)
  - Compose BOM (gestiona versiones de Compose)
- Lifecycle / ViewModel
  - androidx.lifecycle:lifecycle-runtime-ktx
  - androidx.lifecycle:lifecycle-viewmodel-compose
- Networking / Serialization
  - com.squareup.retrofit2:retrofit
  - com.squareup.retrofit2:converter-kotlinx-serialization (converter para kotlinx.serialization)
  - org.jetbrains.kotlinx:kotlinx-serialization-json
- Utilidades de test (unit / androidTest)
  - junit, espresso-core, compose ui test artifacts
- Icons
  - androidx.compose.material:material-icons-extended

Versiones (referencia rápida)
- AGP (Android Gradle Plugin): definido en `gradle/libs.versions.toml` (ej. agp = "9.2.1")
- Compose BOM: `composeBom` (ej. "2026.02.01")
- Retrofit: `2.11.0` (según `libs.versions.toml`)
- kotlinx-serialization-json: `1.7.3`

Notas finales
------------
- La app usa la API pública https://api.dictionaryapi.dev/ — revisa límites o disponibilidad si obtienes errores de red.
- Si quieres cambiar la URL base o ajustar el cliente Retrofit, edita `AppContainer.kt`.

