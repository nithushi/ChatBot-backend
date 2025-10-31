# 🤖 ChatBot Backend (Spring Boot)

This project is the Spring Boot backend service for a simple AI chatbot. It acts as a secure proxy between the React frontend and the OpenAI API.

## Purpose

The primary role of this application is to:
1.  Receive a `prompt` from the frontend application via a REST API endpoint.
2.  Securely forward this prompt to the OpenAI ChatGPT API, using a private API key.
3.  Receive the response from OpenAI and send it back to the frontend to be displayed to the user.

## Technologies Used

* **Java 17**
* **Spring Boot 3.5.6**
* **Spring Web** (for the REST controller)
* **Maven**

## ⚙️ Configuration & Setup

Before running the application, you **must** create a configuration file to store your OpenAI API key.

1.  **Create the properties file:**
    Inside the `src/main/resources/` directory, create a new file named `application.properties`.

    > **Note:** This file is already listed in `.gitignore`, so your secret API key will not be committed to GitHub.

2.  **Add Configuration:**
    Open the new `application.properties` file and add the following lines. Make sure to replace `SK-YOUR_SECRET_API_KEY` with your actual OpenAI key.

    ```properties
    # OpenAI API Configuration
    openai.api.url=[https://api.openai.com/v1/chat/completions](https://api.openai.com/v1/chat/completions)
    openai.api.model=gpt-3.5-turbo
    openai.api.key=SK-YOUR_SECRET_API_KEY
    ```

## 🚀 How to Run

1.  **Clone the repository:**
    ```bash
    git clone [YOUR_REPOSITORY_URL]
    cd ChatBot-backend
    ```

2.  **Run the application using the Maven wrapper:**
    * On macOS/Linux:
        ```bash
        ./mvnw spring-boot:run
        ```
    * On Windows:
        ```bash
        ./mvnw.cmd spring-boot:run
        ```

3.  The server will start and run on `http://localhost:8080`.

## API Endpoint

* **URL:** `/api/chat`
* **Method:** `POST`
* **Request Body (JSON):**
    ```json
    {
      "prompt": "Hello, how are you?"
    }
    ```
* **Response:** A plain text string with the chatbot's response.
