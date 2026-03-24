Student Management REST API (Spring Boot + MySQL)
Title: Development of a RESTful API using Spring Boot with MySQL for performing CRUD operations on Student data.

Aim: To design and implement a backend application using Spring Boot that can handle basic database operations (Create, Read, Update, Delete) for a Student entity and store data in MySQL.

Tech Stack:- 
Java
Spring Boot
Spring Web
Spring Data JPA
MySQL
IntelliJ IDEA / Eclipse
Postman (for API testing)


Project Layout :
com.example.restapi

├── controller      → Handles HTTP requests
├── service         → Contains business logic
├── repository      → Database interaction layer
├── model           → Entity classes
└── RestapiApplication.java


🧩 Module Explanation
🔹Model Layer: Defines the structure of Student data.

Attributes:
id (Primary Key)
name
course

🔹 Repository Layer: Acts as a bridge between application and database.
 Extends JPA Repository
Provides inbuilt methods like save(), findAll(), deleteById()
🔹 Service Layer
Contains core application logic.
Processes data before sending to controller
Communicates with repository
🔹 Controller Layer
Handles API requests and responses.

Base URL:
/api/students
🌐 API Endpoints

🔸 Fetch All Students
Method: GET

http://localhost:8080/api/students
🔸 Create New Student

Method: POST
http://localhost:8080/api/students

Request Body:

{
  "name": "Rahul",
  "course": "Spring Boot"
}
🔸 Update Student Details

Method: PUT
http://localhost:8080/api/students/{id}

Request Body:

{
  "name": "Updated Name",
  "course": "Updated Course"
}
🔸 Delete Student

Method: DELETE

http://localhost:8080/api/students/{id}


▶️ Running the Application
Open project in IDE
Run the main class
Server starts at:
http://localhost:8080
🧪 API Testing

Tool used: Postman / Thunder Client
Tested all endpoints:
GET
POST
PUT
DELETE
✅ Outcome

Successfully built a REST API
All CRUD operations are working
Data is stored and retrieved from MySQL database

<img width="1512" height="982" alt="Screenshot 2026-03-24 at 3 31 09 PM" src="https://github.com/user-attachments/assets/279cc789-28af-46f2-ac24-735ec8a1f23b" />
<img width="1512" height="982" alt="Screenshot 2026-03-24 at 3 32 01 PM" src="https://github.com/user-attachments/assets/273787db-9e80-4fcc-963b-93828f592f04" />
<img width="1512" height="982" alt="Screenshot 2026-03-24 at 3 32 14 PM" src="https://github.com/user-attachments/assets/b4c0bbf7-4b4c-4bd6-b6f3-8d1458280ca4" />
<img width="1512" height="982" alt="Screenshot 2026-03-24 at 3 48 15 PM" src="https://github.com/user-attachments/assets/ce01a499-3f99-4489-a23f-c61ffcac0cc9" />


