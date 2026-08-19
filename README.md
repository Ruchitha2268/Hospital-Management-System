\# 🏥 Hospital Management System



A console-based \*\*Hospital Management System\*\* developed using \*\*Java\*\* and \*\*Object-Oriented Programming (OOP)\*\* concepts. The system helps manage patients, doctors, appointments, and billing through a simple menu-driven interface.



\## 📌 Project Overview



The Hospital Management System is designed to simplify basic hospital operations by providing separate modules for patient management, doctor management, appointment scheduling, and bill generation.



This project demonstrates the practical implementation of Java programming concepts such as:



\* Encapsulation

\* Inheritance

\* Abstraction

\* Polymorphism

\* Interfaces

\* Collections

\* Exception Handling

\* Constructors

\* Method Overriding



\## ✨ Features



\### 👤 Patient Management



\* Add new patients

\* View all patients

\* Search patients using Patient ID

\* Store patient details such as:



&#x20; \* Name

&#x20; \* Age

&#x20; \* Phone

&#x20; \* Disease

&#x20; \* Blood Group



\### 👨‍⚕️ Doctor Management



\* Add doctors

\* View all doctors

\* Store doctor details such as:



&#x20; \* Name

&#x20; \* Age

&#x20; \* Phone

&#x20; \* Specialization

&#x20; \* Consultation Fee



\### 📅 Appointment Management



\* Book appointments

\* Select patient and doctor

\* Store appointment date and time

\* View appointment information



\### 💰 Billing



\* Generate patient bills

\* Calculate:



&#x20; \* Consultation fee

&#x20; \* Medicine charges

&#x20; \* Room charges

\* Display the total bill amount



\### 🔎 Search



\* Search patients using Patient ID

\* Display complete patient information



\## 🛠️ Technologies Used



\* \*\*Programming Language:\*\* Java

\* \*\*Concepts:\*\* Object-Oriented Programming

\* \*\*Collections:\*\* ArrayList

\* \*\*Exception Handling:\*\* Custom Exception

\* \*\*Development Environment:\*\* VS Code / Command Prompt

\* \*\*Version Control:\*\* Git \& GitHub



\## 🧠 OOP Concepts Used



\### 1. Encapsulation



Private variables are used inside classes and accessed through methods such as getters and setters.



Example:



```java

private int id;

private String name;

```



\### 2. Inheritance



`Patient`, `Doctor`, and `Receptionist` inherit common properties from the `Person` class.



```java

public class Patient extends Person

```



\### 3. Abstraction



`Person` is an abstract class containing the abstract method:



```java

public abstract void displayDetails();

```



\### 4. Polymorphism



The `displayDetails()` method is overridden by different child classes.



```java

@Override

public void displayDetails()

```



\### 5. Interface



The `Billable` interface defines the billing operation.



```java

public interface Billable {

&#x20;   double calculateBill();

}

```



The `Bill` class implements this interface.



\### 6. Exception Handling



A custom `HospitalException` is used to handle cases such as a patient or doctor not being found.



\## 📂 Project Structure



```text

Hospital-Management-System/

│

├── Main.java

├── Person.java

├── Patient.java

├── Doctor.java

├── Receptionist.java

├── Appointment.java

├── Billable.java

├── Bill.java

├── Hospital.java

├── HospitalException.java

├── .gitignore

└── README.md

```



\## ▶️ How to Run



\### Prerequisites



Install \*\*Java JDK 8 or later\*\*.



Check whether Java is installed:



```cmd

java --version

```



Check the Java compiler:



```cmd

javac --version

```



\### Clone the Repository



```cmd

git clone https://github.com/abhibandari755/Hospital-Management-System.git

```



Navigate into the project:



```cmd

cd Hospital-Management-System

```



\### Compile the Project



```cmd

javac \*.java

```



\### Run the Application



```cmd

java Main

```



\## 🖥️ Main Menu



```text

==========================================

&#x20;      HOSPITAL MANAGEMENT SYSTEM

==========================================



1\. Patient Management

2\. Doctor Management

3\. Appointment Management

4\. Generate Bill

5\. Search Patient

6\. Exit



Enter your choice:

```



\## 🔄 Application Workflow



```text

Start

&#x20; ↓

Main Menu

&#x20; ↓

Select Module

&#x20; ↓

Patient / Doctor / Appointment / Billing

&#x20; ↓

Perform Operation

&#x20; ↓

Display Result

&#x20; ↓

Return to Main Menu

&#x20; ↓

Exit

```



\## 🚀 Future Enhancements



The current version is a console-based application. Future versions can include:



\* MySQL database integration using JDBC

\* User authentication and login

\* Admin, Doctor, and Receptionist roles

\* Complete CRUD operations

\* Appointment cancellation

\* Patient discharge management

\* Medicine and pharmacy management

\* Laboratory management

\* Room and bed management

\* Graphical User Interface using JavaFX or Swing

\* Database persistence

\* Reports and analytics



\## 🎯 Learning Outcomes



This project provides practical experience with:



\* Java programming

\* OOP principles

\* Class design

\* Inheritance and abstraction

\* Interfaces

\* Collections

\* Exception handling

\* Git and GitHub

\* Software project organization



\## 👩‍💻 Author



\*\*Abhinaya Sri Bandari\*\*



B.Tech – Computer Science and Engineering (AI \& ML)



\## 📄 License



This project is created for educational and academic purposes.

