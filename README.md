# Library Management System (Java)
Console app to manage books and magazines. Records are saved in `library.txt`.

## Run
    javac *.java
    java Main

## Features
Add, view, update, delete, search, input validation, file saving.

## OOP concepts
| Concept | Where |
|---|---|
| Classes and objects | All classes; `new Book(...)` in Main |
| Encapsulation | private fields with getters/setters |
| Inheritance | Book and Magazine extend LibraryItem |
| Polymorphism | `item.getDetails()` behaves differently per type |
| Abstraction | abstract class LibraryItem |
| Interface | Manageable, implemented by LibraryManager |
| Exception handling | try/catch and InvalidInputException |
