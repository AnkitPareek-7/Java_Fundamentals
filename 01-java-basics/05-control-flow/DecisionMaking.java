/*
 ============================================================================
  Topic: Decision Making (Conditionals & Switch-Case) in Java
 ============================================================================

 What is Decision Making?
 - Allowing a program to execute certain blocks of code only when specific
   conditions evaluate to true.

 Concepts covered:
 1. if statement
 2. if - else statement
 3. if - else if - else ladder
 4. Nested if conditions
 5. Traditional switch - case (with break & default)
 6. Enhanced Switch expression (Java 14+)
*/

public class DecisionMaking {

    public static void main(String[] args) {

        System.out.println("========== 1. IF - ELSE IF - ELSE LADDER ==========");
        int codingMarks = 88;

        if (codingMarks >= 90) {
            System.out.println("Grade: A+ (Exceptional DSA & Coding Skills)");
        } else if (codingMarks >= 80) {
            System.out.println("Grade: A (Strong Problem Solver)");
        } else if (codingMarks >= 70) {
            System.out.println("Grade: B (Good Fundamentals)");
        } else if (codingMarks >= 50) {
            System.out.println("Grade: C (Needs More Practice)");
        } else {
            System.out.println("Grade: F (Failed - Retake Test)");
        }


        System.out.println("\n========== 2. NESTED IF STATEMENTS ==========");
        int age = 21;
        boolean hasValidDrivingLicense = true;

        if (age >= 18) {
            System.out.println("Age Check: Eligible by age.");
            if (hasValidDrivingLicense) {
                System.out.println("License Check: Valid. You can drive the car!");
            } else {
                System.out.println("License Check: Invalid. Apply for driving license first.");
            }
        } else {
            System.out.println("Age Check: Minor. Cannot drive.");
        }


        System.out.println("\n========== 3. TRADITIONAL SWITCH - CASE ==========");
        // The switch expression can test: byte, short, char, int, enum, and String
        String dayOfWeek = "Wednesday";

        switch (dayOfWeek) {
            case "Monday":
                System.out.println("Start of the work week: Focus on DSA & LeetCode.");
                break; // break is critical; without it, execution falls through to the next case!
            case "Wednesday":
                System.out.println("Midweek Check: Java Fundamentals & OOP revision.");
                break;
            case "Friday":
                System.out.println("Sprint finish: Mock interviews & project work.");
                break;
            case "Saturday":
            case "Sunday":
                System.out.println("Weekend: Build personal projects & rest.");
                break;
            default:
                System.out.println("Regular weekday learning routine.");
                break;
        }


        System.out.println("\n========== 4. ENHANCED SWITCH (ARROW SYNTAX - Java 14+) ==========");
        // Arrow syntax (->) does NOT need break; prevents accidental fall-through bugs!
        int experienceYears = 3;

        String role = switch (experienceYears) {
            case 0 -> "Fresher / Intern";
            case 1, 2 -> "Junior Software Engineer";
            case 3, 4, 5 -> "SDE-2 (Software Development Engineer)";
            default -> "Senior / Staff Engineer";
        };

        System.out.println("Experience: " + experienceYears + " years --> Role: " + role);
    }
}

/*
Output :

========== 1. IF - ELSE IF - ELSE LADDER ==========
Grade: A (Strong Problem Solver)

========== 2. NESTED IF STATEMENTS ==========
Age Check: Eligible by age.
License Check: Valid. You can drive the car!

========== 3. TRADITIONAL SWITCH - CASE ==========
Midweek Check: Java Fundamentals & OOP revision.

========== 4. ENHANCED SWITCH (ARROW SYNTAX - Java 14+) ==========
Experience: 3 years --> Role: SDE-2 (Software Development Engineer)
*/
