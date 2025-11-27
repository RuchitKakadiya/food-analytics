# Food Analytics (Java 21 + Spring Boot)

This is a small Spring Boot project that reads food data from a JSON file and exposes some APIs to do basic calculations like average calories, top favorite items, and best protein-to-cost meals.

The assignment was to load JSON data, parse it, and expose results using REST endpoints.  
I have implemented two versions:
1. A simple version (more readable, loops, no Lombok)
2. A more optimized version (streams + Lombok) – optional  (i put it in comment in code (mostly service layer))

Most of the work is in the service layer where the JSON is parsed and calculations are done.

---

## Technologies Used
- Java 21
- Spring Boot 3
- Maven
- Jackson (JSON parsing)
- Postman (for API testing)



## How to Run

#  (Because of my 8080 port not Available i used 9090)

1. Make sure Java **21** is installed.
2. Clone the repo:
3. Open the project in IntelliJ or run:
4. The application starts on: http://localhost:9090



---

## API Endpoints 

These endpoints use the `FoodService` and return the assignment results.

### 1. Average calories of purchased foods

### 2. Top 3 favorite dishes (under 1000 calories)

### 3. Top 3 protein-to-cost meals


---

## Postman Collection

You can import the Postman collection from:


It contains all 3 API requests.

---

## Notes
- Most Important I Used 9090 Port.
- The JSON file is loaded only once during startup.
- All results are calculated using in-memory data.
- The code tries to keep readability over optimization.

## Author
Ruchit Kakadiya 
(Java / Spring Boot Developer)
