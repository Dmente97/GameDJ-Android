
---

# 🟧 **ANDROID (GameDJ-Android)**


---

```
# 📱 GameDJ – Aplicación Android

Este repositorio contiene la **aplicación Android del proyecto GameDJ**, desarrollada en **Kotlin** utilizando **Jetpack Compose**, **Room**, **MVVM**, **Retrofit** y arquitectura limpia.

La app permite:

- Ver lista de juegos 🎮  
- Crear reseñas 📝  
- Autenticarse en la app (login) 🔐  
- Manejar base de datos local con Room 🗄️  
- Consumir un backend propio mediante Retrofit 🌐  

---

## 🚀 Tecnologías Utilizadas

- **Kotlin**
- **Jetpack Compose**
- **Material 3**
- **ViewModel + StateFlow**
- **Navigation Compose**
- **Room**
- **Retrofit + Gson**
- **Coroutines**
- **KSP**
- **Gradle Kotlin DSL**

---

## 📦 Requisitos Previos

Instalar:

- **Android Studio Hedgehog o superior**
- **JDK 17**
- Dispositivo/emulador con **Android 13+**

---

Conexión al Backend

La app se comunica con el backend mediante Retrofit en:

app/src/main/java/com/example/gamedj/data/remote/RetrofitProvider.kt

Ejemplo de configuración:

private const val BASE_URL = "http://TU_SERVIDOR:8080/"

🧱 Arquitectura del Proyecto
app/
 ├── data/
 │   ├── dao/           → DAO de Room
 │   ├── db/            → Base de datos Room
 │   ├── model/         → Entidades locales
 │   ├── remote/        → DTOs + Retrofit
 │   └── repository/    → Repositorios
 ├── ui/
 │   ├── controller/    → ViewModels
 │   └── screens/       → Pantallas Compose
 ├── MainActivity.kt
 └── build.gradle.kts


🖼️ Funcionalidades Principales

🔐 Autenticación de usuarios

🎮 Listado de juegos desde API

🗄️ Cache local con Room

📝 Creación de reseñas

📸 Captura de fotos con CameraX

🎨 UI moderna con Material 3 y Compose


👨‍💻 Autor

Daniel Méndez
Proyecto académico – Aplicación Android
