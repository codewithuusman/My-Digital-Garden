# My Digital Garden

A habit tracker for Android built with Kotlin and Jetpack Compose.

Instead of just checking boxes, you "plant seeds" (habits) and water them each day to keep their streaks alive.

<p>
<img width="200" alt="My Digital Garden screenshot 1" src="https://github.com/user-attachments/assets/f665754b-c836-451a-8270-fff90b1c3f98" />
<img width="200" alt="My Digital Garden screenshot 2" src="https://github.com/user-attachments/assets/194c6887-6683-4392-bb80-6b4dce57ffa5" />
<img width="200" alt="My Digital Garden screenshot 3" src="https://github.com/user-attachments/assets/b24390cc-2bbe-43f6-849b-5f95048f9bfa" />
<img width="200" alt="My Digital Garden screenshot 4" src="https://github.com/user-attachments/assets/40d9de5a-b859-4a5d-8a13-1266b413ac23" />
</p>

## What it does

- Add a habit with a name and a daily or weekly frequency.
- Tick a habit to "water" it and mark it done.
- Each habit shows its current streak.
- Everything is saved locally in Room, so your garden is still there after you close the app.

## Stack

Kotlin, Jetpack Compose (Material 3), MVVM, Room, Coroutines and Flow, Compose Navigation.

## How to run

Clone the repo, open it in Android Studio and run the `app` configuration. No API keys or setup needed.

## Code layout

```
app/src/main/java/com/example/mydigitalgarden
├── Database     Room database, DAO and entities
├── Homescreen   home screen and habit list
├── Addhabit     add-habit screen
├── viewmodel    GardenViewModel
├── ui           theme (colors, type)
└── MainActivity.kt   entry point and navigation
```

More of my work: [codewithuusman.github.io](https://codewithuusman.github.io)
