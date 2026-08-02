# Subscription Management System in Java

A desktop-based subscription management application developed using Java Swing and object-oriented programming principles.

The application is designed to manage journals, subscribers, subscriptions, and payment information through a graphical user interface.

## Features

- Add and manage journals
- Add individual subscribers
- Add corporate subscribers
- Create and manage subscriptions
- Store subscriber information
- Manage payment details
- Display journal records
- Display subscriber records
- Display subscription records
- Graphical user interface developed with Java Swing

## Technologies Used

- Java
- Java Swing
- Object-Oriented Programming
- Java Collections
- Event-Driven Programming
- File Handling
- Eclipse IDE

## Object-Oriented Programming Concepts

- Classes and Objects
- Inheritance
- Encapsulation
- Abstraction
- Polymorphism
- Constructors
- Collections

## Project Structure

```text
subscription-management-system-java/
├── src/
│   └── Project/
│       ├── Corporation.java
│       ├── DateInfo.java
│       ├── Distributor.java
│       ├── Individual.java
│       ├── Journal.java
│       ├── PaymentInfo.java
│       ├── Subscriber.java
│       ├── Subscription.java
│       └── mainGUI.java
├── main.jar
└── README.md
```

## How to Run the JAR File

Make sure Java is installed on your computer.

Open a terminal in the downloaded project folder and run:

```bash
java -jar main.jar
```

You can also double-click `main.jar` if executable JAR files are associated with Java on your computer.

## How to Run Using Eclipse

1. Download or clone the repository.
2. Open Eclipse.
3. Select **File → Import**.
4. Select **Existing Projects into Workspace** or create a new Java project.
5. Add the `src` folder to the project.
6. Open `mainGUI.java`.
7. Select **Run As → Java Application**.

## Main Classes

- `Journal` — Stores journal information
- `Subscriber` — Base class for subscriber types
- `Individual` — Represents individual subscribers
- `Corporation` — Represents corporate subscribers
- `Subscription` — Stores subscription information
- `PaymentInfo` — Manages payment details
- `Distributor` — Manages journals, subscribers, and subscriptions
- `mainGUI` — Provides the graphical user interface

## Download and Run

1. Download the repository as a ZIP file.
2. Extract the downloaded ZIP file.
3. Open the extracted folder.
4. Run the following command:

```bash
java -jar main.jar
```

## Author

**Ali Hasanli**  
Computer Engineering Student
