# 🌍 Live Currency Converter in Java

A Java-based real-time Currency Converter application that fetches live exchange rates using a public API and converts between multiple international currencies. This project demonstrates Java networking, API integration, Object-Oriented Programming (OOP), and data parsing techniques.

---

## 📌 Project Overview

This application allows users to convert currencies dynamically using **live exchange rates** retrieved from an external API. It ensures accurate and up-to-date conversions between different currencies.

Developed as part of the **Pinnacle Labs Java Development Internship**.

---

## ✨ Features

* 🌐 Live exchange rate fetching using API
* 💱 Multi-currency conversion support
* 🧠 Object-Oriented Programming (OOP) design
* 🔄 Continuous conversion option
* ⚡ Fast and accurate calculations
* 🛡️ Input validation and error handling
* 💻 Console-based user interface

---

## 🏗️ Project Structure

```text id="proj1"
CurrencyConverter/
│
├── Main.java
├── CurrencyService.java
└── CurrencyConverter.java
```

---

## ⚙️ How It Works

1. The application fetches real-time exchange rates from a public API:

   ```
   https://open.er-api.com/v6/latest/USD
   ```

2. The JSON response is parsed to extract currency rates.

3. Users select:

   * Source currency
   * Target currency
   * Amount

4. The system calculates and displays the converted value instantly.

---

## 🖥️ Sample Output

```text id="out1"
==================================
   LIVE CURRENCY CONVERTER
==================================

Fetching live exchange rates...

Available Currencies:
USD INR EUR GBP JPY AUD CAD

From Currency: USD
To Currency: INR
Amount: 100

100.00 USD = 8300.00 INR

Convert again? (Y/N): N
Thank you for using the Live Currency Converter!
```

---

## 🚀 How to Run

### 1. Clone the Repository

```bash id="run1"
git clone <your-repo-url>
```

### 2. Navigate to Project Folder

```bash id="run2"
cd Pinnacle-Live-Currency-Converter-Java
```

### 3. Compile Java Files

```bash id="run3"
javac *.java
```

### 4. Run the Program

```bash id="run4"
java Main
```

---

## 🛠️ Technologies Used

* Java
* Object-Oriented Programming (OOP)
* Java Networking (HttpURLConnection)
* REST API Integration
* JSON Parsing (Manual)
* Exception Handling
* Collections Framework

---

## 📚 Key Learning Outcomes

* Working with REST APIs in Java
* Handling HTTP requests and responses
* Parsing JSON data without external libraries
* Designing modular OOP applications
* Improving error handling and input validation
* Building real-world Java applications

---

## 🔮 Future Enhancements

* GUI version using Java Swing / JavaFX
* Live currency search dropdown
* Historical exchange rate charts
* Favorite currency list
* Offline caching system
* Multi-currency batch conversion

---

## 👩‍💻 Author

**Sakshi**
Java Development Internship – Pinnacle Labs

---

## ⭐ Acknowledgement

This project was developed as part of a Java internship assignment to strengthen skills in API integration and object-oriented software design.
