# My Digital Garden 🌱

> A modern, gamified habit tracker built with **Kotlin** and **Jetpack Compose**.

**My Digital Garden** turns personal growth into a nurturing experience. Instead of just checking boxes, users "plant seeds" (habits) and water them daily to keep their streaks alive. This project demonstrates modern Android development practices, including persistent local storage and reactive UI.

<p align="center">
  
<img width="200" height="2400" alt="Image" src="https://github.com/user-attachments/assets/f665754b-c836-451a-8270-fff90b1c3f98" />
<img width="200" height="2400" alt="Image" src="https://github.com/user-attachments/assets/194c6887-6683-4392-bb80-6b4dce57ffa5" />

<img width="200" height="2400" alt="Image" src="https://github.com/user-attachments/assets/b24390cc-2bbe-43f6-849b-5f95048f9bfa" />
 <img width="200" height="2400" alt="Image" src="https://github.com/user-attachments/assets/40d9de5a-b859-4a5d-8a13-1266b413ac23" />




</p>

## ✨ Features

* **🌱 Plant Habits:** Create custom habits with specific names and frequencies (Daily/Weekly).
* **💧 Track Progress:** Interactive checkboxes to "water" your plants and mark habits as complete.
* **🔥 Streak System:** Automatically calculates and displays current streaks for each habit.
* **💾 Persistent Storage:** All data is saved locally using **Room Database**, so you never lose your garden.
* **🎨 Modern UI:** A clean, organic interface built 100% with **Jetpack Compose** and Material3.

## 🛠️ Tech Stack

This project is built using the latest recommended Android tools:

* **Language:** [Kotlin](https://kotlinlang.org/)
* **UI Framework:** [Jetpack Compose](https://developer.android.com/jetpack/compose) (Material3)
* **Architecture:** MVVM (Model-View-ViewModel)
* **Database:** [Room](https://developer.android.com/training/data-storage/room) (SQLite abstraction)
* **Asynchronous:** [Coroutines](https://kotlinlang.org/docs/coroutines-overview.html) & [Flow](https://kotlinlang.org/docs/flow.html)
* **Navigation:** Compose Navigation

## 📂 Project Structure

The app follows a clean architecture pattern:

```text
com.example.mydigitalgarden
├── data              # The "Backend" (Room Database, DAO, Entities)
├── homescreen        # The UI Screens (Home, Add Habit)
├── ui.theme          # App styling (Colors, Type, Themes)
└── MainActivity.kt   # Entry point & Navigation setup
