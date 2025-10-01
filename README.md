<h1>💰 Expense Tracker Web Application</h1>

<h2>🎯 Project Overview</h2>

Expense Tracker is a modern web application that helps users track their incomes and expenses efficiently.
This project is built using Spring Boot (Backend) and a simple, responsive HTML/CSS/JS frontend.

Anudip Project: A complete full-stack project demonstrating integration between frontend and backend, database management, and CRUD operations.

<h2>🛠 Features</h2>

Add, edit, and delete transactions (Income/Expense)

Categorize transactions (Salary, Food, Travel, Friend, Other)

Track balance, total income, and total expenses dynamically

Filter transactions by type, category, or friend

Mobile-friendly and responsive UI

<h2>🧱 Tech Stack</h2>
Layer	Technology
Frontend	HTML, CSS, JavaScript
Backend	Spring Boot (Java)
Database	MySQL
IDE	IntelliJ IDEA
Deployment	Optional: Localhost

<h2>⚙️ Database Setup</h2>

Create MySQL table:
CREATE TABLE transactions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    type ENUM('income','expense') NOT NULL,
    category VARCHAR(100) NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    note VARCHAR(255),
    date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

DB Name: expense_tracker

Update application.properties

<h2>🖼 Screenshots</h2>

<img width="1920" height="1020" alt="Screenshot 2025-10-01 120020" src="https://github.com/user-attachments/assets/fd1de01a-80ba-4118-be4c-8a2d7342fb94" />

<h2>🌟 Creativity & Notes</h2>

Dynamic summary cards for income, expenses, and balance

Filters to search transactions quickly

Fully responsive UI for mobile and desktop

Impressive full-stack Anudip project ready to show

Run this project in less than 5 minutes and impress anyone with a complete full-stack application! ✅

<h2>👨‍💻 Author</h2>

Shekhar Shelke – MCA Student | Anudip Foundation

