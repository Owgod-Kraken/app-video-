# PersonasApp - Gestion de Personas con Voz

Aplicacion Android desarrollada en Kotlin con Jetpack Compose que permite gestionar un registro de personas usando SQLite (Room) con un modulo de voz (TextToSpeech) para leer la informacion de cada persona.

## Estructura del Proyecto

```
app/src/main/java/com/owgod/personasapp/
├── PersonasApplication.kt          # Application class (inicializa Room DB)
├── MainActivity.kt                  # Activity principal con Compose
├── data/
│   ├── entity/Persona.kt           # Entidad Room con campos de persona
│   ├── dao/PersonaDao.kt           # DAO con operaciones CRUD + busqueda
│   ├── database/PersonaDatabase.kt # Base de datos Room (singleton)
│   └── repository/PersonaRepository.kt # Repository pattern
├── viewmodel/
│   └── PersonaViewModel.kt         # ViewModel con StateFlow (MVVM)
└── ui/
    ├── PersonasApp.kt              # Composable raiz
    ├── theme/                      # Material Design 3 theme
    │   ├── Color.kt
    │   ├── Theme.kt
    │   └── Type.kt
    ├── navigation/
    │   ├── NavRoutes.kt            # Rutas de navegacion
    │   └── PersonasNavHost.kt      # Navigation host
    └── screens/
        ├── list/PersonaListScreen.kt    # Lista de personas (RecyclerView/LazyColumn)
        ├── form/PersonaFormScreen.kt    # Formulario agregar/editar
        └── detail/PersonaDetailScreen.kt # Detalle + modulo de voz
```

## Como Funciona SQLite/Room

- **Entity (`Persona.kt`)**: Define la tabla `personas` con campos: id (autogenerado), nombre, direccion, calle, codigo_postal, ciudad, estado
- **DAO (`PersonaDao.kt`)**: Interface con funciones `insert`, `update`, `delete`, `getAll`, `getById`, `search`, ordenamiento por nombre/ciudad
- **Database (`PersonaDatabase.kt`)**: Singleton de Room que crea/gestiona la base de datos SQLite
- **Repository (`PersonaRepository.kt`)**: Capa intermedia que abstrae el acceso a datos del DAO

Room genera automaticamente la implementacion SQL a partir de las anotaciones `@Entity`, `@Dao`, `@Query`, etc.

## Como Funciona el Modulo de Voz

- Se usa `android.speech.tts.TextToSpeech` en la pantalla de detalle
- Se inicializa con `DisposableEffect` para manejar el ciclo de vida correctamente
- Al presionar "Leer datos en voz alta", construye un texto con todos los datos de la persona
- Se configura el idioma a espanol de Mexico (`Locale("es", "MX")`)
- Se libera el recurso TTS al salir de la pantalla (`onDispose`)

## Funcionalidades

- **CRUD completo**: Agregar, editar, eliminar personas con confirmacion
- **Busqueda**: Buscar por nombre, ciudad o estado
- **Ordenamiento**: Por nombre o ciudad
- **Voz**: Lectura en voz alta de datos de persona seleccionada
- **Validaciones**: Todos los campos son obligatorios
- **Material Design 3**: Tema dinamico, soporte modo oscuro
- **Arquitectura MVVM**: ViewModel + StateFlow + Repository

## Instrucciones para Ejecutar

### Desde Android Studio
1. Abrir el proyecto en Android Studio
2. Sincronizar Gradle
3. Ejecutar en emulador o dispositivo fisico (API 26+)

### Instalar APK directamente
1. Descargar `app-debug.apk` de la carpeta `/apk`
2. Transferir al dispositivo Android
3. Habilitar "Instalar desde fuentes desconocidas" en Configuracion > Seguridad
4. Abrir el APK e instalar

## Requisitos

- Android 8.0 (API 26) o superior
- Android Studio Hedgehog o superior
- JDK 17
