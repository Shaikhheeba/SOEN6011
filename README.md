Standard Deviation Calculator GUI
A Java Swing application that calculates the standard deviation of a list of numbers provided by the user. It features a graphical user interface (GUI) for input and output, and includes robust error handling for invalid input.

 Features
- User-friendly GUI built with Java Swing
- Accepts comma-separated numeric input
- Calculates and displays the standard deviation
- Custom parsing of numeric input without using `Double.parseDouble`
- Includes detailed error messages for invalid inputs
- Semantic versioning implemented (`1.0.0`)
- Comprehensive unit tests using JUnit 5

 Getting Started
 Prerequisites
- Java Development Kit (JDK) 8 or higher
- Maven or your preferred build tool (optional, but recommended)
- An IDE like IntelliJ IDEA, Eclipse, or NetBeans (optional)
 Running the Application
1. Clone or download the repository.
2. Compile and run the main class:
bash
javac -d bin src/stats/StandardDeviationGui.java src/stats/InvalidInputException.java
java -cp bin stats.StandardDeviationGui

Running Tests
JUnit 5 is used for testing.

Project Structure
StandardDeviationGui.java: Main GUI application with logic for parsing input, calculating standard deviation, and displaying results.
InvalidInputException.java: Custom exception for invalid input.
StandardDeviationGuiTest.java: JUnit 5 test class covering parsing, calculation, and utility methods.

How It Works
The user enters comma-separated numbers into the input field.
On clicking "Calculate", the program parses the input into doubles using a custom parser.
It calculates the standard deviation using the standard formula.
Results or error messages are displayed in a read-only text area.
The application uses semantic versioning (1.0.0).
