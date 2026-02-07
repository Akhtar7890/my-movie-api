# Movie Management API

A simple Java Spring Boot RESTful API for managing a movie collection.

## Features
* **In-memory Storage:** Uses an `ArrayList` to manage movie records.
* **Input Validation:** Ensures titles are not blank and descriptions meet length requirements.

## API Endpoints

| Method | Endpoint | Description | Constraints |
| :--- | :--- | :--- | :--- |
| **POST** | `/api/movies` | Add a new movie | Needs `title` and `description` |
| **GET** | `/api/movies/{id}` | Get movie by ID | Returns 404 if not found |

## How to Run
1. Open the project in IntelliJ IDEA.
2. Ensure you have **JDK 17+** installed.
3. Run the `MovieApiApplication.java` file.
4. The server will start on `http://localhost:8080`.

## Sample Request (Postman)
**URL:** `POST http://localhost:8080/api/movies`  
**Body:**
```json
{
  "title": "Interstellar",
  "description": "A team of explorers travel through a wormhole in space."
}"# my-movie-api" 
"# my-movie-api" 
