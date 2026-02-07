# Movie Management API (Backend)

A simple Java Spring Boot RESTful API for managing a movie collection.

## Features
* **In-memory Storage:** Uses an `ArrayList` to manage movie records.
* **Input Validation:** Ensures titles are not blank and descriptions meet length requirements.

## API Endpoints

| Method | Endpoint | Description | Constraints |
| :--- | :--- | :--- | :--- |
| **POST** | `/api/movies` | Add a new movie | Needs `title` and `description` |
| **GET** | `/api/movies/{id}` | Get movie by ID | Returns 404 if not found |



## 🚀 Live Demo & Testing
**Base URL:** `https://my-movie-api-production-1e1a.up.railway.app/api/movies`

As this is a backend-only service, you can verify its functionality using a web browser for reading data, or tools like **Postman** for sending data.

### 1. View Movie List (Browser)
To verify the server is active, click the link below:
[View Live Movie JSON](https://my-movie-api-production-1e1a.up.railway.app/api/movies)
or paste the base url in the browser`https://my-movie-api-production-1e1a.up.railway.app/api/movies`
*(Note: If no movies have been added yet, it will return an empty list `[]` or whitelabel error.)*

### 2. Add a Movie using Postman (Recommended)
To add a movie to the live database, follow these exact steps:
1. **Open Postman** and create a new request.
2. **Set Method:** Change the dropdown from `GET` to `POST`.
3. **Enter URL:** `https://my-movie-api-production-1e1a.up.railway.app/api/movies`
4. **Configure Body:**
    - Click the **Body** tab.
    - Select the **raw** radio button.
    - Change the dropdown on the right from `Text` to **JSON**.
5. **Paste the Data:**
   ```json
   {
     "title": "Inception",
     "description": "A thief who steals corporate secrets through dream-sharing technology."
   }