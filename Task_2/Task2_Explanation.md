# Student Management System – Console Application

## Project Overview

The **Student Management System** is a menu-driven Java console application developed to demonstrate the practical use of Java programming concepts and Object-Oriented Programming. The application allows users to perform basic CRUD (Create, Read, Update, Delete) operations on student records. It provides features to add new students, view all student details, search for a student using their ID, update student information, and delete student records. The application stores student data in an in-memory `ArrayList` and offers a simple, interactive interface through the Java console.

## Project Files

The project consists of two Java source files. The `Student.java` file represents the model class that stores the details of a student, including the student ID, name, and marks. It also contains methods for accessing and modifying data using getters and setters, along with a method that automatically determines the student's letter grade based on the marks obtained.

The `StudentManagementSystem.java` file contains the main application logic. It provides a menu-driven console interface that enables users to perform operations such as adding new students, viewing all student records, searching for a student by ID, updating student marks, deleting student records, and exiting the application. This file also handles user input validation and manages the collection of student objects using an `ArrayList`.

## Running the Project

To compile the project, use the command `javac *.java`, which compiles all Java source files. After successful compilation, execute the application using the command `java StudentManagementSystem`.

## Implementation Details

The application uses a single `Scanner` object to accept user input from the console. It reads menu options, student names, student IDs, and marks entered by the user. A helper method named `readInt()` is implemented to safely read integer values. This method uses a `try-catch` block with `Integer.parseInt()` to prevent the application from crashing when invalid or non-numeric input is entered. If an invalid value is provided, the program displays an error message and prompts the user to enter a valid number.

Loops are used throughout the application to improve usability and simplify data processing. The main menu operates inside a `while` loop, allowing users to repeatedly perform operations until they choose the Exit option. The application uses a for-each loop to display all student records and a traditional `for` loop to calculate the total marks and class average. The `readInt()` method also uses a `while` loop to continue requesting input until the user enters a valid integer.

Conditional statements play an important role in controlling the program's behavior. A `switch` statement is used to process the user's menu selection and execute the corresponding operation. The `getGrade()` method in the `Student` class uses an `if-else-if` ladder to determine the appropriate grade based on the student's marks. Additional validation is performed using conditional statements to ensure that marks remain within the valid range of 0 to 100 before a student record is added or updated.

## Sample Workflow

The application begins by displaying a menu with multiple options. The user can add a student by entering the student's name and marks, after which the system automatically assigns a unique student ID and calculates the corresponding grade. The user can then view all stored student records along with the class average, search for a student using their ID, update the marks of an existing student, or delete a student record if it is no longer required. The application continues running until the user selects the Exit option from the menu.

## Concepts Used

This project reinforces several important Java programming concepts. It demonstrates the use of classes and objects by representing each student as an object of the `Student` class. Encapsulation is implemented by declaring data members as private and providing public getter and setter methods for controlled access. The application makes extensive use of `ArrayList` to store and manage student records dynamically. It also demonstrates the use of loops, conditional statements, methods, exception handling, and the `Scanner` class for interactive user input. Together, these concepts create a simple yet effective CRUD-based console application.

## Conclusion

The Student Management System successfully demonstrates how Java can be used to build an interactive console-based application. It combines fundamental programming concepts such as loops, conditional statements, methods, exception handling, and collections with Object-Oriented Programming principles like classes, objects, and encapsulation. The project provides practical experience in designing a menu-driven application that manages data efficiently while reinforcing the core concepts of Java programming.
