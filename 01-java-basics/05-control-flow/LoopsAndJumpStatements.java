/*
 ============================================================================
  Topic: Loops and Jump Statements (break & continue) in Java
 ============================================================================

 What is a Loop?
 - A control structure that repeatedly executes a block of code as long as a
   specified condition remains true.

 Types of Loops covered:
 1. for loop (fixed number of iterations known in advance)
 2. while loop (entry-controlled: checks condition BEFORE execution)
 3. do - while loop (exit-controlled: GUARANTEES at least ONE execution)
 4. enhanced for-each loop (traversing arrays / collections cleanly)
 5. break statement (exits loop immediately)
 6. continue statement (skips the rest of current iteration)
 7. Labeled break / continue (breaking out of outer loops)
*/

public class LoopsAndJumpStatements {

    public static void main(String[] args) {

        System.out.println("========== 1. STANDARD FOR LOOP ==========");
        // Syntax: for (initialization; condition; increment/decrement)
        System.out.print("Counting 1 to 5: ");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();


        System.out.println("\n========== 2. WHILE LOOP (ENTRY CONTROLLED) ==========");
        // Used when the number of iterations is NOT known beforehand
        int batteryLevel = 3;
        while (batteryLevel > 0) {
            System.out.println("Phone active. Battery: " + batteryLevel + " bar(s)");
            batteryLevel--;
        }
        System.out.println("Battery drained. Phone shutting down.");


        System.out.println("\n========== 3. DO - WHILE LOOP (EXIT CONTROLLED) ==========");
        // Executes AT LEAST ONCE even if the condition is initially false!
        int balance = 0;
        do {
            System.out.println("Executing ATM transaction once even with balance = " + balance);
        } while (balance > 100); // Condition is false, so loop stops after 1 iteration


        System.out.println("\n========== 4. ENHANCED FOR-EACH LOOP ==========");
        // Clean syntax to iterate over elements without index management
        String[] techStack = {"Java", "Spring Boot", "MySQL", "Docker", "Git"};
        System.out.print("Learning Stack: ");
        for (String tech : techStack) {
            System.out.print(tech + " | ");
        }
        System.out.println();


        System.out.println("\n========== 5. BREAK AND CONTINUE STATEMENTS ==========");
        // continue: skips current iteration when number is odd
        System.out.print("Even numbers (using continue): ");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 != 0) {
                continue; // Skip odd numbers
            }
            System.out.print(i + " ");
        }
        System.out.println();

        // break: stop searching once target is found
        int target = 7;
        System.out.print("Searching for " + target + ": ");
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
            if (i == target) {
                System.out.println("--> Found target " + target + "! Stopping loop with break.");
                break;
            }
        }


        System.out.println("\n========== 6. LABELED BREAK (NESTED LOOPS) ==========");
        // In nested loops, standard break only exits the INNER loop.
        // A labeled break exits the specified OUTER loop completely!
        outerLoop:
        for (int row = 1; row <= 3; row++) {
            for (int col = 1; col <= 3; col++) {
                if (row == 2 && col == 2) {
                    System.out.println("Breaking outerLoop at row=" + row + ", col=" + col);
                    break outerLoop; // Exits both loops!
                }
                System.out.println("Cell [" + row + "][" + col + "]");
            }
        }
    }
}

/*
Output :

========== 1. STANDARD FOR LOOP ==========
Counting 1 to 5: 1 2 3 4 5 

========== 2. WHILE LOOP (ENTRY CONTROLLED) ==========
Phone active. Battery: 3 bar(s)
Phone active. Battery: 2 bar(s)
Phone active. Battery: 1 bar(s)
Battery drained. Phone shutting down.

========== 3. DO - WHILE LOOP (EXIT CONTROLLED) ==========
Executing ATM transaction once even with balance = 0

========== 4. ENHANCED FOR-EACH LOOP ==========
Learning Stack: Java | Spring Boot | MySQL | Docker | Git | 

========== 5. BREAK AND CONTINUE STATEMENTS ==========
Even numbers (using continue): 2 4 6 8 10 
Searching for 7: 1 2 3 4 5 6 7 --> Found target 7! Stopping loop with break.

========== 6. LABELED BREAK (NESTED LOOPS) ==========
Cell [1][1]
Cell [1][2]
Cell [1][3]
Cell [2][1]
Breaking outerLoop at row=2, col=2
*/
