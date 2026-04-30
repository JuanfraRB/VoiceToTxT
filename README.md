# VoiceToText - Gestor de Notas de Voz

VoiceToText es una aplicación Android moderna diseñada para capturar pensamientos e ideas mediante el reconocimiento de voz de Google. La aplicación utiliza una arquitectura robusta, una interfaz de usuario atractiva basada en Material 3 y persiste los datos de forma local para asegurar que tu información esté siempre disponible.

## 🚀 Características

- **Reconocimiento de Voz**: Integración directa con el motor de Google para convertir audio en texto de forma rápida y precisa.
- **Persistencia Local**: Uso de **Room Database** para almacenar todas tus notas de voz de manera segura en el dispositivo.
- **Diseño Premium**: Interfaz limpia y moderna con componentes de **Material 3**, incluyendo efectos visuales de entrada y diálogos expansivos.
- **Gestión de Notas**:
    - Listado dinámico con `RecyclerView` y `ListAdapter`.
    - Borrado intuitivo mediante gestos de deslizamiento (*swipe*) a izquierda o derecha con opción de deshacer.
    - Vista detallada de notas largas en un diálogo con scroll.
- **Navegación Fluida**: Menú lateral tipo hamburguesa (*Navigation Drawer*) y navegación mediante el componente de *Jetpack Navigation*.
- **Arquitectura**: Implementación de **ViewModel** y **LiveData** para una gestión eficiente del ciclo de vida y estabilidad ante rotaciones de pantalla.

## 📦 Estructura del Proyecto

El proyecto está organizado en dos módulos:
1.  **`app`**: El módulo principal que contiene la lógica de la aplicación de notas, la base de datos y la interfaz de usuario específica.
2.  **`lib-plantilla`**: Una **librería personalizada** que actúa como base, proporcionando recursos comunes, estilos y fragmentos reutilizables.

## 🛠️ Utilización de la Librería Personalizada (`lib-plantilla`)

Para integrar y utilizar esta librería en el proyecto, se han seguido estos pasos:

1.  **Creación del Módulo**: Se generó un módulo de tipo *Android Library* dentro del proyecto para centralizar componentes genéricos.
2.  **Definición de Componentes Base**: Se implementaron fragmentos como `SplashFragment` (pantalla de bienvenida con animaciones) y `AboutFragment` (información del desarrollador).
3.  **Viculación en Gradle**:
    - En `settings.gradle.kts`, se incluyó el módulo: `include(":lib-plantilla")`.
    - En el `build.gradle.kts` de la aplicación, se añadió como dependencia: `implementation(project(":lib-plantilla"))`.
4.  **Reutilización de Navegación**: El grafo de navegación principal de la app (`nav_graph.xml`) utiliza los fragmentos de la librería, permitiendo un flujo de usuario coherente entre la base y la funcionalidad específica de voz a texto.

## 💾 Persistencia con Room

La gestión de datos se realiza mediante Room, siguiendo el patrón de diseño recomendado por Google:

- **Entity (`Note`)**: Representa la tabla de la base de datos con campos para el texto reconocido y la fecha de creación.
- **DAO (`NoteDao`)**: Define los métodos de acceso a datos (insertar, eliminar y consultar todas las notas ordenadas por fecha).
- **Database (`AppDatabase`)**: Gestiona la instancia de la base de datos SQLite de forma eficiente y segura.
- **ViewModel (`NoteViewModel`)**: Actúa como puente entre la base de datos y la interfaz de usuario, garantizando que los datos sobrevivan a los cambios de configuración del dispositivo (como el giro de pantalla).

## 🛠️ Tecnologías Utilizadas

- **Lenguaje**: Java
- **UI**: Material 3, View Binding, RecyclerView, Motion/Animations.
- **Arquitectura**: Jetpack Navigation, ViewModel, LiveData.
- **Base de Datos**: Room.
- **Voz**: Google Speech Recognition API.

---
¡Disfruta gestionando tus notas de voz con estilo!
