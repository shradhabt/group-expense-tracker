💸 Group Expense Manager – Backend

A Spring Boot backend application to manage group trips and expenses.
It helps users create trips, add people, record expenses, calculate balances, settle up debts, and export expenses to Excel.

This project is inspired by apps like Splitwise and is designed using clean layered architecture.

🚀 Features
Create and manage Trips
Add / remove People in a trip
Add, update, delete Expenses
Support for partial beneficiaries per expense
Calculate individual balances
Settle up debts with minimal transactions
Export trip expenses to Excel
RESTful APIs with clean separation of concerns
MongoDB as the database

🛠️ Tech Stack
Java 8+
Spring Boot
Spring Data MongoDB
MongoDB
Apache POI (Excel export)
Maven
Lombok

Prerequisites
Java 8 or higher
Maven
MongoDB (local or cloud)

🔧 Configuration
MongoDB configuration (application.properties)
spring.data.mongodb.uri=mongodb://localhost:27017/group-expense-db
spring.application.name=group-expense-manager
server.port=8080

▶️ Running the Application
# Clone the repository
git clone https://github.com/your-username/group-expense-manager.git

# Navigate to project
cd group-expense-manager

# Run the application
mvn spring-boot:run

The application will start at:
👉 http://localhost:8080

📌 API Endpoints
🧳 Trip APIs
Method	Endpoint	Description
POST	/api/trip/add-trip	Create a trip
GET	/api/trip/	Get all trips
GET	/api/trip/{tripId}	Get trip by ID
DELETE	/api/trip/{tripId}	Delete trip
POST	/api/trip/{tripId}/add-person	Add person to trip
DELETE	/api/trip/{tripId}/delete-person	Remove person
GET	/api/trip/search?query=	Search trips
💰 Expense APIs
Method	Endpoint	Description
POST	/api/expense/add-expense	Add or update expense
GET	/api/expense/{tripId}/all-expenses	Get all expenses
DELETE	/api/expense/{expenseId}	Delete expense
GET	/api/expense/{tripId}/balances	Get balances
GET	/api/expense/trip/{tripId}/expenses	Filter expenses by date
🔁 Settlement APIs
Method	Endpoint	Description
POST	/api/settlement/{tripId}/settle-up	Settle balances
📤 Export APIs
Method	Endpoint	Description
GET	/api/export/{tripId}	Export expenses to Excel
🧮 Settlement Logic (How it Works)

Calculates net balance per person
Creditors (positive balance) and debtors (negative balance)
Uses a greedy algorithm

Minimizes number of transactions
Automatically generates settlement records
