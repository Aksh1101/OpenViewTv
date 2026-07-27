# OpenViewTV 📺

**OpenViewTV** is a modern Android TV application built with **Jetpack Compose for TV** that lets users discover and stream free, high-quality videos from the **Pixabay API**. The app follows clean architecture principles, smooth TV navigation, and a focus-first user experience optimized for D-pad remote controls.


---

## ✨ Features

### 🏠 Home Screen
- Browse curated video collections
- Dynamic content fetched from the Pixabay Video API
- High-quality thumbnails
- Horizontally scrollable, TV-friendly rows
- Full D-pad navigation support

### 🎬 Details Screen
- Large video preview
- Video metadata
- "Watch Now" action
- TV-focused UI with focus animations on buttons

### ▶️ Video Player
- Media3 ExoPlayer integration
- Full-screen playback
- Hardware-accelerated video rendering
- Smooth playback experience

### 📺 Android TV Experience
- Fully navigable using D-pad
- Focus-aware UI components
- TV-optimized layouts with large touch targets
- Modern Material 3 design

---

## 📱 Screens

| Screen | Description |
|--------|-------------|
| **Splash** | App branding with smooth navigation into Home |
| **Home** | Featured videos, browsing, and category rows |
| **Details** | Video information, hero preview, and Watch button |
| **Player** | Full-screen video playback |

---

## 🏗 Architecture

The project follows **MVVM + Clean Architecture** principles.

```
UI (Jetpack Compose)
        │
        ▼
   ViewModel
        │
        ▼
  Repository
        │
        ▼
 Retrofit API
        │
        ▼
  Pixabay API
```

---

## 🛠 Tech Stack

| Category | Tools |
|---|---|
| **Language** | Kotlin |
| **UI** | Jetpack Compose, Material 3, Compose Navigation |
| **Architecture** | MVVM, Repository Pattern, StateFlow, Hilt (DI) |
| **Networking** | Retrofit, OkHttp, Gson |
| **Image Loading** | Coil 3 |
| **Video Playback** | AndroidX Media3 ExoPlayer |
| **Async** | Kotlin Coroutines |

---

## 📂 Project Structure

```
app/
│
├── core/
│   ├── model/
│   ├── network/
│   ├── repository/
│   └── ui/
│
├── feature/
│   ├── splash/
│   ├── home/
│   ├── details/
│   └── player/
│
├── navigation/
│
└── di/
```

---

## 📷 Screenshots

<p align="center">
  <img src="screenshots/home.png" width="45%">
  <img src="screenshots/details.png" width="45%">
</p>

<p align="center">
  <img src="screenshots/player.png" width="45%">
  <img src="screenshots/splash.png" width="45%">
</p>

---

## 🚀 Getting Started

### 1. Clone the repository
```bash
git clone https://github.com/yourusername/OpenViewTV.git
```

### 2. Open the project
Open the project in **Android Studio**.

### 3. Add your Pixabay API Key
Create a `local.properties` file if it doesn't already exist, and add:
```properties
PIXABAY_API_KEY=YOUR_API_KEY
```
Expose the key through `BuildConfig` and sync the project.

### 4. Run
Connect an Android TV device or launch the Android TV Emulator, then press **▶ Run** in Android Studio.

---

## ✅ Current Features (v1.0)

- Splash Screen
- Home Screen
- Details Screen
- Video Player
- Pixabay Video API Integration
- Dynamic Video Loading
- Thumbnail Loading
- Compose Navigation
- Hilt Dependency Injection
- Retrofit Networking
- Media3 ExoPlayer
- TV Focus Navigation
- Focus Animations
- Material 3 UI

---

## 💡 Why OpenViewTV?

Most streaming applications focus on subscription-based content. **OpenViewTV** demonstrates how to build a modern Android TV experience around freely available video content while following current Android development best practices.

It serves both as a functional media application and as a showcase of Android TV development using **Jetpack Compose**, **Media3**, and a clean **MVVM architecture**.

---

## 🧡 Built With

- Kotlin
- Jetpack Compose
- Android TV
- Hilt
- Retrofit
- Coil
- Media3 ExoPlayer
- Pixabay Video API

---
