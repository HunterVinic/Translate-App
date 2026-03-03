# 🦠 COVID-19 Thailand Dashboard with Google Translate (JavaFX)

A JavaFX desktop application that fetches real-time COVID-19 data from Thailand’s Ministry of Public Health API and displays it in a structured dashboard UI.

This project also includes a Google Translate integration class for translating text using Google Translation API.

---

## 👨‍💻 Author

Sheshehang Limbu(HunterVinic)

---

## 🚀 Features

- 🌐 Fetches live COVID-19 data from Thailand government API
- 📊 Displays:
  - Transaction Date
  - Total Cases
  - New Cases
  - Total Deaths
  - New Deaths
  - Total Recovered
  - New Recovered
- 🔄 JSON parsing using JSON.simple
- 🌍 Optional Google Translate API integration
- 🖥 Desktop GUI built with JavaFX
- 🔗 HTTP requests using OkHttp
- 🔐 HTTPS connection for translation API

---

## 🛠 Tech Stack

- Java 11+
- JavaFX
- OkHttp
- JSON.simple
- Google Gson
- HttpsURLConnection

---

## 🌍 Data Sources

COVID-19 API:
https://covid19.ddc.moph.go.th/api/Cases/today-cases-all

Google Translate API:
https://translation.googleapis.com/language/translate/v2

---

## 📂 Project Structure

.
├── src/
│   └── com/example/finalss/
│       ├── TestFinalAPI.java
│       └── GoogleTranslate.java
├── pom.xml (if using Maven)
└── README.md

---

## 📦 Required Dependencies (Maven Example)

<dependencies>

    <dependency>
        <groupId>com.squareup.okhttp3</groupId>
        <artifactId>okhttp</artifactId>
        <version>4.9.3</version>
    </dependency>

    <dependency>
        <groupId>com.googlecode.json-simple</groupId>
        <artifactId>json-simple</artifactId>
        <version>1.1.1</version>
    </dependency>

    <dependency>
        <groupId>com.google.code.gson</groupId>
        <artifactId>gson</artifactId>
        <version>2.10</version>
    </dependency>

</dependencies>

---

## ▶️ How It Works

### 1️⃣ COVID Dashboard

1. OkHttp sends GET request to government API
2. JSON response is parsed
3. First object from JSON array is extracted
4. Data inserted into JavaFX Text components
5. UI displayed using VBox and HBox layouts

### 2️⃣ Google Translate Class

1. Encodes input text
2. Sends HTTPS request to Google Translate API
3. Parses JSON response using Gson
4. Extracts translated text
5. Returns translated result

---

## ▶️ Run the Application

If using IntelliJ:

1. Install JavaFX SDK
2. Configure VM options:

--module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.fxml

3. Run:

TestFinalAPI.java

---

## 🖥 UI Layout Overview

Main VBox
 ├── Date Box
 ├── Confirmed Case Section
 ├── Total Case Box
 ├── New Case Section (HBox)
 ├── Death Section (HBox)
 └── Recovery Section (HBox)

---

## ⚠️ Important Notes

- Internet connection required
- API must be active
- JavaFX must be configured properly
- Google API key must be valid
- API keys should NOT be committed publicly

⚠️ Security Warning:
Never expose your Google API key in public repositories.
Use environment variables instead.

Example:

export GOOGLE_API_KEY=your_key_here

---

## 📈 Possible Improvements

- Add charts (LineChart / BarChart)
- Add automatic refresh timer
- Add dark/light theme toggle
- Add province-level breakdown
- Improve error handling UI
- Refactor into MVC architecture
- Move API calls to separate service layer

---

## 🎯 Project Type

Desktop Application  
Government API Integration  
JavaFX GUI Project  
Translation API Integration  

Suitable for:
- Academic submission
- Java portfolio project
- API integration demonstration
- Desktop data visualization showcase

---

## 📜 License

Copyright (c) 2026 Sheshehang Limbu

All rights reserved.

This project may not be copied, modified, or distributed
without explicit permission from the author.
