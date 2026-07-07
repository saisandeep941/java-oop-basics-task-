# Java Basics & OOP – Project Explanation

## Project Overview

This project demonstrates the fundamental concepts of Java programming along with the core principles of Object-Oriented Programming (OOP). It includes examples of loops, conditional statements, arrays, classes, objects, encapsulation, inheritance, abstraction, and polymorphism. The project is designed to help understand how Java programs are structured and how OOP concepts are applied in real-world applications.

## Project Files

The project consists of several Java source files, each serving a specific purpose. The `BasicsDemo.java` file demonstrates Java programming fundamentals such as `if-else` statements, `switch` statements, `for`, `while`, and `do-while` loops, along with one-dimensional and two-dimensional arrays. It also performs common array operations like traversal, finding the maximum value, calculating the sum, and computing the average.

The `Animal.java` file is an abstract base class that demonstrates encapsulation and abstraction. It contains private data members, getter and setter methods, and declares the abstract method `makeSound()`, which must be implemented by all subclasses.

The `Dog.java` and `Cat.java` files extend the `Animal` class. These classes demonstrate inheritance by reusing the properties and methods of the parent class while also providing their own implementations of the `makeSound()` method. This illustrates runtime polymorphism through method overriding.

The `Main.java` file serves as the entry point of the application. It creates objects of different classes, invokes their methods, and demonstrates the implementation of Java basics and Object-Oriented Programming concepts together.

## Running the Project

To compile the project, use the command `javac *.java` to compile all Java source files. After successful compilation, execute the program using the command `java Main`.

## Object-Oriented Programming Concepts Used

A **class** is a blueprint that defines the properties and behaviors of an object. In this project, `Animal`, `Dog`, and `Cat` are classes. An **object** is an instance of a class. For example, creating an object such as `new Dog("Rex", 3, "Labrador")` allocates memory for the object and allows it to use the attributes and methods defined in the class.

**Encapsulation** is implemented by declaring the data members `name` and `age` as private in the `Animal` class. These fields cannot be accessed directly from outside the class. Instead, they are accessed and modified through public getter and setter methods. This approach protects the data and allows validation, such as preventing invalid age values, thereby improving data security and maintaining the integrity of the object.

**Inheritance** is demonstrated by allowing the `Dog` and `Cat` classes to extend the `Animal` class using the `extends` keyword. This enables both subclasses to inherit common fields and methods from the parent class, reducing code duplication while allowing each subclass to define its own unique properties and behaviors.

**Polymorphism** is achieved through method overriding. The `Animal` class declares the abstract method `makeSound()`, and each subclass provides its own implementation. When objects of `Dog` and `Cat` are stored in an `Animal` reference and the `makeSound()` method is called, Java automatically executes the appropriate implementation based on the actual object type at runtime. This behavior is known as runtime polymorphism or dynamic method dispatch.

**Abstraction** is implemented using the abstract `Animal` class. The class defines the common structure and behavior expected from all animal objects while leaving the implementation of `makeSound()` to the subclasses. This hides implementation details and provides a clear and consistent interface for all derived classes.

## Conclusion

This project successfully demonstrates Java programming fundamentals and the major Object-Oriented Programming principles. It shows how encapsulation protects data using private variables and getter/setter methods, how inheritance enables code reuse by extending a parent class, how polymorphism allows different objects to exhibit different behaviors through a common interface, and how abstraction provides a common framework while hiding implementation details. Overall, the project offers a practical understanding of Java basics and the effective use of Object-Oriented Programming concepts.
