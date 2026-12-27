/*
 ============================================================================
  Topic: Operators in Java
 ============================================================================

 What is an Operator?
 - Special symbols that perform specific operations on one, two, or three operands,
   and then return a result.

 Types of Operators covered:
 1. Arithmetic Operators (+, -, *, /, %)
 2. Unary Operators (++, --, +, -) [Pre-increment vs Post-increment]
 3. Relational / Comparison Operators (==, !=, >, <, >=, <=)
 4. Logical Operators (&&, ||, !) [Short-circuit behavior]
 5. Assignment & Compound Operators (=, +=, -=, *=, /=, %=)
 6. Ternary Operator (condition ? val1 : val2)
 7. Bitwise Operators (&, |, ^, ~, <<, >>)
*/

public class Operators {

    public static void main(String[] args) {

        System.out.println("========== 1. ARITHMETIC OPERATORS ==========");
        int a = 20;
        int b = 6;
        System.out.println("a + b = " + (a + b)); // 26
        System.out.println("a - b = " + (a - b)); // 14
        System.out.println("a * b = " + (a * b)); // 120
        System.out.println("a / b (Integer Division) = " + (a / b)); // 3 (fractional part truncated!)
        System.out.println("a / (double)b (Decimal)   = " + (a / (double)b)); // 3.3333333333333335
        System.out.println("a % b (Remainder/Modulus) = " + (a % b)); // 2

        // Division type casting example:
        int num1 = 10;
        int num2 = 4;
        double c = num1/num2;
                // this will calculate the decimal division of int values and then assign it to c, and converts it to the double, resulting in 2.0
        System.out.println("\n Division Type Casting: " ); // 2.5
        System.out.println("(double) num1 / num2 = " + (double) num1 / num2);
        System.out.println("num1 / (double) num2 = " + num1 / (double) num2);
        System.out.println("double c = num1 / num2 = " + c);
        

        System.out.println("\n========== 2. UNARY OPERATORS (PRE vs POST INCREMENT) ==========");
        int x = 5;
        // Post-increment: USE the value first, THEN increment
        int postResult = x++;
        System.out.println("Post-increment (x++): used = " + postResult + ", current x = " + x);

        int y = 5;
        // Pre-increment: INCREMENT first, THEN use the value
        int preResult = ++y;
        System.out.println("Pre-increment  (++y): used = " + preResult + ", current y = " + y);


        System.out.println("\n========== 3. RELATIONAL OPERATORS ==========");
        int score = 85;
        System.out.println("score == 100 : " + (score == 100)); // false
        System.out.println("score != 100 : " + (score != 100)); // true
        System.out.println("score >= 75  : " + (score >= 75));  // true
        System.out.println("score < 50   : " + (score < 50));   // false


        System.out.println("\n========== 4. LOGICAL OPERATORS & SHORT-CIRCUITING ==========");
        boolean hasGoodCgpa = true;
        boolean hasStrongSkills = true;
        boolean isFresher = false;

        // Logical AND (&&): true if BOTH conditions are true
        System.out.println("Ready for SDE Interview (AND): " + (hasGoodCgpa && hasStrongSkills));

        // Logical OR (||): true if AT LEAST ONE condition is true
        System.out.println("Eligible for Drive (OR)      : " + (hasGoodCgpa || isFresher));

        // Logical NOT (!): inverts the boolean value
        System.out.println("Not a Fresher (!)            : " + (!isFresher));

        // Short-circuiting demonstration:
        // In (false && ...), Java does NOT evaluate the right side because result is guaranteed false.
        int check = 10;
        boolean shortCircuitTest = (5 > 10) && (++check > 10);
        System.out.println("Short-circuit: check value remains " + check + " because ++check was never evaluated!");


        System.out.println("\n========== 5. TERNARY OPERATOR ==========");
        // Syntax: condition ? expressionIfTrue : expressionIfFalse
        int marks = 78;
        String examResult = (marks >= 40) ? "PASSED" : "FAILED";
        System.out.println("Exam Status: " + examResult);

        // Nested Ternary
        int targetPackage = 18;
        String tier = (targetPackage >= 20) ? "Tier-1 (Product Super-Dream)" :
                      (targetPackage >= 10) ? "Tier-2 (Product Dream)" : "Tier-3";
        System.out.println("Offer Category: " + tier);


        System.out.println("\n========== 6. BITWISE OPERATORS ==========");
        // Operates on individual bits of numbers (5 in binary: 0101, 3 in binary: 0011)
        int p = 5; // 0101
        int q = 3; // 0011
        System.out.println("5 & 3 (Bitwise AND) : " + (p & q)); // 0001 = 1
        System.out.println("5 | 3 (Bitwise OR)  : " + (p | q)); // 0111 = 7
        System.out.println("5 ^ 3 (Bitwise XOR) : " + (p ^ q)); // 0110 = 6
        System.out.println("5 << 1 (Left Shift, multiply by 2): " + (p << 1)); // 10
        System.out.println("5 >> 1 (Right Shift, divide by 2) : " + (p >> 1)); // 2
    }
}

/*
Output :

========== 1. ARITHMETIC OPERATORS ==========
a + b = 26
a - b = 14
a * b = 120
a / b (Integer Division) = 3
a / (double)b (Decimal)   = 3.3333333333333335
a % b (Remainder/Modulus) = 2

========== 2. UNARY OPERATORS (PRE vs POST INCREMENT) ==========
Post-increment (x++): used = 5, current x = 6
Pre-increment  (++y): used = 6, current y = 6

========== 3. RELATIONAL OPERATORS ==========
score == 100 : false
score != 100 : true
score >= 75  : true
score < 50   : false

========== 4. LOGICAL OPERATORS & SHORT-CIRCUITING ==========
Ready for SDE Interview (AND): true
Eligible for Drive (OR)      : true
Not a Fresher (!)            : true
Short-circuit: check value remains 10 because ++check was never evaluated!

========== 5. TERNARY OPERATOR ==========
Exam Status: PASSED
Offer Category: Tier-2 (Product Dream)

========== 6. BITWISE OPERATORS ==========
5 & 3 (Bitwise AND) : 1
5 | 3 (Bitwise OR)  : 7
5 ^ 3 (Bitwise XOR) : 6
5 << 1 (Left Shift, multiply by 2): 10
5 >> 1 (Right Shift, divide by 2) : 2
*/
