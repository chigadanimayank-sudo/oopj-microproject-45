# Person, Student and Researcher Profile (Statement 45)

## Author
Name: Mayank Chigadani | USN: 2BL25CS053 | GitHub: chigadanimayank-sudo

## Problem statement
 Person → Student → Researcher A three-level inheritance chain where each level adds fields (person details, then enrolment, then research area) and each constructor calls super() to initialize the level above.                                                                                                
 
## OOP concepts used
| Concept | Where |
|---|---|
| Multilevel inheritance | Student.java extends Person, Researcher.java extends Student |
| super() | Constructors in Student.java and Researcher.java |
| Constructor chaining | Researcher -> Student -> Person |
| Method overriding | printProfile() in Student.java and Researcher.java |

## How to compile and run
    javac src/*.java
    java -cp src Main

## Sample input and expected output
The input values are fixed in Main.java.

```
Person constructor called
Student constructor called
Researcher constructor called

--- Complete Profile ---
Name          : Mayank
Age           : 23
Roll No       : CS101
Course        : M.Tech CSE
Research Area : Machine Learning

--- Invalid age test ---
Error: Age must be positive, got -5
```
