# First Project Java Spring

## Description
This is a basic Spring Boot application developed for the Vistula University assignment. It demonstrates the Model-View-Controller (MVC) pattern using Thymeleaf.

## How to Run
1. Ensure Java 17+ and Maven are installed.
2. Run the command: `mvn spring-boot:run`
3. Open a browser and navigate to `http://localhost:8080`

## Endpoints

### 1. Root Endpoint
- **URL:** `GET http://localhost:8080/`
- **Description:** Returns a simple string message.
- **Response:** "Hello Vistula, in my first Spring controller."
![img.png](img.png)
### 2. Greeting Endpoint (MVC)
- **URL:** `GET http://localhost:8080/greeting?name=User`
- **Description:** Renders an HTML view displaying a greeting and an image.
- **Parameters:** `name` (Optional, default is "World").
- **Visual Result:** Displays "Hello, User!" followed by the custom image.
![img_1.png](img_1.png)