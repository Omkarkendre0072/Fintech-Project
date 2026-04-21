# NeoBank - Full Stack Fintech Application

NeoBank is a modern, dynamic, full-stack fintech web application designed for seamless banking experiences. It features a stunning glassmorphic UI, a robust Java Spring Boot backend, and a secure MySQL database integration. 

## 🚀 Key Features

*   **Dynamic Data Connectivity**: Real-time integration with a MySQL database via JDBC.
*   **Secure Authentication**: JWT-based authentication and user authorization, with BCrypt password hashing.
*   **Intelligent FinAdvisor AI**: Interactive dashboard chatbot that analyzes transaction history and delivers tailored financial advice.
*   **Loans & EMI Simulator**: Specialized portal predicting prime interest rates via a simulated CIBIL score checker, coupled with a dynamic EMI loan calculator.
*   **Live Dashboard & Statements**: Interactive transaction history with filtering (All, Credits, Debits), visual spending charts, and 1-click **PDF Statement Downloads**.
*   **Real-time Transactions & Alerts**: Fully functional `Credit` and `Debit` endpoints. Triggers rich **Toast Notifications** natively bound to the navigation bell icon.
*   **Financial Control**: Daily spending limit configuration built into the payment cycle interceptor.
*   **Modern UI/UX**: Fluid responsive frontend featuring glassmorphism, contextual micro-interactions, dark theme, and complete Indian Rupee (₹) localization.

## 🛠️ Technology Stack

*   **Frontend**: HTML5, CSS3, JavaScript (Vanilla), Chart.js, Lucide Icons.
*   **Backend**: Java 17+, Spring Boot 3.2.4 (Web, JDBC).
*   **Database**: MySQL 8.0.
*   **Security**: jjwt (JSON Web Tokens), jBCrypt.

## 📦 Setting Up the Project Locally

### 1. Database Setup
1. Ensure you have **MySQL Server** installed and running on port `3306`.
2. Create a database named `neobank`.
3. The application will automatically create the `users`, `accounts`, and `transactions` tables the first time you run it, using `schema.sql`.
4. (Optional) Update your database credentials in `backend/src/main/resources/application.properties` if your username/password differ from `root` and `root123`.

### 2. Running the Backend Server
You can run the backend server using Maven. Navigate to the `backend` folder and run:
```bash
mvn spring-boot:run
```
The backend API server will start on `http://localhost:8080`.
*(Note: The application is configured to serve the frontend HTML files automatically. No separate web server is required!)*

### 3. Accessing the Application
1. Open your browser and go to `http://localhost:8080`.
2. To test the connected app, log in using the seamlessly generated seeded account:
   * **Email:** `user@demo.com`
   * **Password:** `password123`
3. Check out the dashboard displaying real INR (₹) balances and try transferring some money!

## 🔗 Core API Endpoints

*   `POST /api/auth/register` - Create a new user profile and corresponding savings account.
*   `POST /api/auth/login` - Authenticate entry and retrieve your JWT access token.
*   `GET /api/user/profile` - Securely fetch user details, available balance, and all executed transactions.
*   `POST /api/transactions/send` - Send money or perform a secure withdrawal (demands valid funds).
*   `POST /api/transactions/credit` - Inject funds safely to your account using simulated methods (UPI/Bank/Card).

*A full **Postman Collection** is included in the project directory (`backend/PostmanCollection.json`) for effortless testing of these APIs.*
