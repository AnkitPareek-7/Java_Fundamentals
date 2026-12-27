/*
 ============================================================================
  Topic: Java Program Structure & Basic Syntax
 ============================================================================
 
 What is Java?
 - Java is a high-level, class-based, object-oriented programming language.
 - Platform Independent: Write Once, Run Anywhere (WORA) thanks to Bytecode & JVM.

 Anatomy of a Java Program:
 1. class: Everything in Java lives inside a class.
 2. main method: The starting door / entry point where JVM begins execution.
 
 Why "public static void main(String[] args)"?
 - public : JVM needs to access this method from outside the class package.
 - static : JVM can call this method directly without creating an object of this class first.
 - void   : It does not return any value back to the JVM after execution.
 - main   : The predefined identifier/name that the JVM searches for as the starting point.
 - String[] args : Accepts command-line arguments passed while running the program.
*/

public class BasicSyntax {

    public static void main(String[] args) {

        // 1. Printing to Console
        // System.out.println() prints the text and moves cursor to a NEW line.
        System.out.println("Hello, Java World!");
        System.out.println("My journey to mastering Core Java starts here.");

        // System.out.print() prints text and keeps cursor on the SAME line.
        System.out.print("Printing without newline: ");
        System.out.print("Part 1, ");
        System.out.print("Part 2.\n"); // '\n' is an escape character for newline

        // 2. Formatted Printing (printf)
        String language = "Java";
        int version = 17;
        System.out.printf("Learning %s version %d+ for SDE preparation.\n", language, version);

        // 3. Comments in Java
        // Single-line comment: used for quick notes

        /*
         * Multi-line comment:
         * Used for explaining logic or temporarily disabling
         * multiple lines of code during debugging.
         */

        /**
         * Documentation comment (Javadoc):
         * Used to generate API documentation using the javadoc tool.
         */

        // 4. Java Naming Conventions (Best Practices):
        // - Classes: PascalCase (e.g., BasicSyntax, BankAccount, StudentService)
        // - Variables & Methods: camelCase (e.g., studentName, calculateTotalSalary())
        // - Constants: UPPER_SNAKE_CASE (e.g., MAX_PRIORITY, PI_VALUE)
        // - Packages: lowercase (e.g., com.learning.basics)

        System.out.println("\nSyntax rules verified successfully!");
    }
}

/*
Output :

Hello, Java World!
My journey to mastering Core Java starts here.
Printing without newline: Part 1, Part 2.
Learning Java version 17+ for SDE preparation.

Syntax rules verified successfully!
*/
