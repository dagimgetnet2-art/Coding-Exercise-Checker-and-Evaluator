Coding Exercise Checker and Evaluator

A desktop-based Java application designed to manage, submit, and automatically evaluate programming assignments for students and teachers. The system provides role-based dashboards, assignment management, code submission, plagiarism detection, and instant feedback for coding exercises.

Features
Teacher Features
Register and login as a teacher
Create and manage programming courses
Add students to courses using usernames
Create and publish coding assignments
Add assignment details such as:
Title
Description
Instructions
Sample Input/Output
Deadline
Evaluate student submissions
Detect compilation errors
Check plagiarism among submissions
View assessment results and submission reports
Student Features
Register and login as a student
View available assignments
Read assignment descriptions and instructions
Submit coding solutions through the editor interface
Receive instant feedback on:
Code correctness
Compilation status
Assessment results
System Architecture

The project follows modular object-oriented programming principles.

Main Components
Main.java – Handles GUI navigation and application control using CardLayout
Register.java – Manages user registration and data storage
Course.java – Handles course information and enrolled students
Assignment.java – Stores assignment details and test cases
Submission.java – Handles code submission and evaluation
PlagiarismDetector.java – Detects identical or similar code submissions
User.java – Base class for all users
Student.java – Represents student users
Teacher.java – Represents teacher users
Technologies Used
Java SE
Java Swing GUI
Object-Oriented Programming (OOP)
Inheritance
Encapsulation
Abstraction
Polymorphism
CardLayout for GUI navigation
Simplified code evaluation logic using input/output comparison
How It Works
Launch the application by running Main.java
Register as either a teacher or student
Login using your credentials
Based on your role:
Teachers can create courses and assignments
Students can view and submit assignments
Submitted code is evaluated using predefined test cases
Results and feedback are displayed instantly