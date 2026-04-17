# RealTicker – AI-Powered Stock Insights Platform 

##  Overview

RealTicker is a full-stack web application that provides stock insights using AI.
It displays top 10 stocks and generates investment suggestions using a HuggingFace LLM.

---

##  Tech Stack

* **Frontend:** React.js
* **Backend:** Spring Boot
* **AI Model:** HuggingFace (Mistral-7B-Instruct)

---

##  Features

*  Top 10 stocks table
*  6-month historical data view
*  AI-powered stock analysis
*  Fast and responsive UI
*  Disclaimer for financial advice

---

##  API Endpoints

### Get Top 10 Stocks

GET /api/stocks/top10

### Get Stock History

GET /api/stocks/{ticker}/history

### Analyze Stock (AI)

POST /api/stocks/{ticker}/analyze

---

##  AI Integration

* Uses HuggingFace inference API
* Model: mistralai/Mistral-7B-Instruct-v0.2
* Input: 6 months historical price data
* Output:

  * Trend (Upward / Downward / Sideways)
  * Risk Level (Low / Medium / High)
  * Suggested Action

---

##  Disclaimer

This is AI-generated analysis and not financial advice.

---

##  How to Run

### Backend

* Run Spring Boot application

### Frontend

* cd frontend
* npm install
* npm start

---

## 📌 Author

* popkowshik
