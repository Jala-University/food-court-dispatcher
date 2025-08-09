# Food Court Order Dispatcher System

Simulates a food court order processing system using FIFO for incoming orders and LIFO for order processing.

## Features
- Customer order generation (500-1000ms intervals)
- Three food services (pizza, coffee, ice cream)
- FIFO order queue for incoming orders
- LIFO processing stacks for each food service
- Configurable simulation duration

### Project Structure
```
food-court-dispatcher/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── university/
│   │           └── jala/
│   │               └── foodcourt/
│   │                   ├── model/
│   │                   │   ├── Order.java
│   │                   │   └── OrderType.java
│   │                   ├── service/
│   │                   │   ├── CustomerService.java
│   │                   │   └── FoodService.java
│   │                   └── Main.java
│   └── test/
│       └── java/
│           └── university/
│               └── jala/
│                   └── foodcourt/
│                       └── service/
│                           └── FoodServiceTest.java
├── docs/
│   ├── class_diagram.puml
│   └── flow_diagram.puml
├── LICENSE
├── pom.xml
└── README.md
```

## How to Run
1. Build with Maven: `mvn clean package`
2. Execute: `java -cp target/classes university.jala.foodcourt.Main`

## Test Cases
Run tests: `mvn test`

Covered scenarios:
- Order creation and properties
- LIFO order processing
- Service type matching
- Queue management

### Class Diagram (docs/class_diagram.puml)
![Class Diagram](https://www.plantuml.com/plantuml/proxy?cache=no&src=https://raw.githubusercontent.com/Jala-University/food-court-dispatcher/main/docs/class_diagram.puml)

### Flow Diagram (docs/flow_diagram.puml)
![Sequence Diagram](https://www.plantuml.com/plantuml/proxy?cache=no&src=https://raw.githubusercontent.com/Jala-University/food-court-dispatcher/main/diagrams/flow_diagram.puml)

This implementation:
- Uses JDK 24 features
- Follows Maven project structure
- Implements FIFO/LIFO hybrid system
- Includes comprehensive documentation
- Has test coverage
- Follows clean code practices
- Uses proper logging for simulation events

To run the simulation:
1. Create a new Maven project in IntelliJ IDEA
2. Replace files with the provided code
3. Build and run the Main class
4. Observe the order processing in console output

The simulation will run for 60 seconds, showing:
- New customer orders
- Orders accepted by food services
- Orders processed in LIFO order