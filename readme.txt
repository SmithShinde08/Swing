JAVA SWING LOGIN & REGISTRATION

A simple desktop login and registration GUI built using standard Java Swing (javax.swing and java.awt), packaged inside a single Main.java file.

FEATURES
- CardLayout Navigation: Switches smoothly between Login and Registration screens within a single window.
- Input Validation: Checks for empty fields, basic email formatting (@ and .), minimum password length (6 characters), and password confirmation matching.
- In-Memory User Store: Uses a HashMap so newly registered accounts can log in immediately during the same session.

PROJECT STRUCTURE
- Main.java: Contains the complete Swing GUI, event listeners, validation logic, and main entry point.

HOW TO COMPILE AND RUN
1. Open a terminal or command prompt in the folder containing Main.java.
2. Compile the code:
   javac Main.java
3. Run the program:
   java Main

DEFAULT TEST ACCOUNT
- Email: student@college.edu
- Password: pass123