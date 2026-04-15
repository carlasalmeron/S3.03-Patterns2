# S3.03 — Patterns 2

**Description**: This project is part of Sprint 3 and focuses on the implementation and understanding of design patterns in Java. In this installment, we explore the **Observer** and **Builder** patterns.

## 📌 Project Statement
The objective is to apply design patterns to solve common software architecture problems:
1.  **Observer Pattern**: Implement a stock market agency system where multiple agents are automatically notified of stock price changes.
2.  **Builder Pattern**: Design a restaurant menu builder that allows for the creation of customized orders with different options (starter, main course, dessert, drink, vegan, or gluten-free options).

## ✨ Features
- **Real-Time Notification (Observer)**: The `StockAgent` notifies all registered agencies whenever the market goes up or down.
- **Step-by-Step Construction (Builder)**: The `MenuBuilder` allows for the fluid creation of `Menu` objects, ensuring the construction process is clear and flexible.
- **Unit Testing**: Test coverage to ensure the correct functioning of the patterns.

## 🛠 Technologies  
- **Backend**: Java 21, Maven
- **Testing**: JUnit 5, JUnit 4

## 🚀 Installation and Execution
1. **Clone the repository**:
   ```bash
   git clone https://github.com/user/patterns-2.git
   ```
2. **Environment Variables**:
   *No environment variables are required for this project.*

3. **Running the application**:
   You can compile the project using Maven:
   ```bash
   mvn clean compile
   ```
   To run the `Main` from the builder package (if necessary):
   ```bash
   mvn exec:java -Dexec.mainClass="builder.Main"
   ```

4. **Testing**:
   To run the unit tests:
   ```bash
   mvn test
   ```
