# Transaction Validation Service – SurePay Assignment

A Spring Boot application that validates bank transaction records from files placed in the `resources/input/` folder.  
Supports both **CSV** and **JSON** formats and produces a report of invalid records.

---

## ✅ How to Run


### 1. Build the application
```
mvn clean install
```

### 2. Run the application
```
./mvnw spring-boot:run
```

The application will automatically scan the '/src/main/resources/input/' folder and generate a report file for each file it finds.
**Note:** The output reports are in the '/src/main/resources/output/' folder
