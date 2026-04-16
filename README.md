# 🐦 𝕏 Clone — Jetpack Compose & Firebase

🚀 A sleek, real-time **Twitter (𝕏) clone** built using **Jetpack Compose** and **Firebase Firestore**, showcasing modern Android development, reactive UI, and cloud integration.

---

## ✨ Features

* 🌍 Real-time global tweet feed
* ✍️ Post tweets instantly
* 🔄 Pull-to-refresh for latest updates
* 🔢 280-character limit with live counter
* ❤️ Like tweets with optimistic UI updates
* 🔍 Search functionality for tweets/users
* 🌙 Modern dark-themed UI (Twitter Black style)
* ⚡ Fast, responsive, and smooth experience

---

## 🛠️ Tech Stack

* **Kotlin**
* **Jetpack Compose (Material 3)**
* **Firebase Firestore**
* **Unidirectional Data Flow (UDF)**
* **Gradle Kotlin DSL**

---

## 📱 App Preview  

<p align="center">
  <img src="screenshots/login.png" width="250" style="margin-right: 20px;"/>
  &nbsp;&nbsp;&nbsp;&nbsp;
  <img src="screenshots/feed.png" width="250"/>
</p>
---

## ⚙️ How It Works

* 🔄 **Real-time Sync:** Firestore updates UI instantly
* ❤️ **Likes:** Handled using atomic increments (`FieldValue.increment(1)`)
* ⚡ **State Management:** Compose state ensures reactive UI updates

---

## ▶️ How to Run the App

1. **Clone the repository**

```id="5b9o2x"
git clone https://github.com/Savree97/Twitter_App.git
```

2. **Open in Android Studio**

* Launch Android Studio
* Click *Open*
* Select the project folder

3. **Firebase Setup**

* Add your `google-services.json` inside:

```id="z6k2m1"
app/
```

* Create a Firestore collection:

```id="x1v8qp"
tweets
```

4. **Run the app**

* Select emulator or device
* Click ▶️ Run

---

## 📌 Requirements

* Android Studio (latest version recommended)
* Firebase project with Firestore enabled
* Android device or emulator

---

## 📂 Project Structure

```id="0h9k2s"
app/
 ┣ ui/
 ┣ data/
 ┣ model/
 ┣ viewmodel/
 ┗ firebase/
screenshots/
```

---

## 👩‍💻 Author  

**Savree Dohar**  

🔗 GitHub:  
https://github.com/Savree97  

---

❤️ Made with love and a passion for building meaningful tech.
