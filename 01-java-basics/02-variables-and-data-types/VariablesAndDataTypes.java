/*
 ============================================================================
  Topic: Variables and Data Types in Java
 ============================================================================

 What is a Variable?
 - A named memory container used to store data values during program execution.

 Data Types in Java are divided into TWO main categories:
 
 1. Primitive Data Types (8 built-in types, stored directly in stack memory):
    - Integer types: byte, short, int, long
    - Floating-point types: float, double
    - Character type: char
    - Boolean type: boolean

 2. Non-Primitive / Reference Data Types:
    - Strings, Arrays, Classes, Interfaces
    - Stores the reference (memory address) pointing to the actual object in heap memory.
*/

public class VariablesAndDataTypes {

    // Instance variables have default values if not explicitly assigned
    static int defaultInt;
    static double defaultDouble;
    static boolean defaultBoolean;
    static String defaultString; // Reference type defaults to null

    public static void main(String[] args) {

        System.out.println("========== 1. THE 8 PRIMITIVE DATA TYPES ==========");

        // 1. byte: 1 byte (8 bits), Range: -128 to 127
        byte age = 21;
        System.out.println("byte value   : " + age + " [Size: 1 byte, Range: " + Byte.MIN_VALUE + " to " + Byte.MAX_VALUE + "]");

        // 2. short: 2 bytes (16 bits), Range: -32,768 to 32,767
        short year = 2026;
        System.out.println("short value  : " + year + " [Size: 2 bytes, Range: " + Short.MIN_VALUE + " to " + Short.MAX_VALUE + "]");

        // 3. int: 4 bytes (32 bits), Default integer type in Java
        int salaryInRupees = 1500000;
        System.out.println("int value    : " + salaryInRupees + " [Size: 4 bytes, Range: " + Integer.MIN_VALUE + " to " + Integer.MAX_VALUE + "]");

        // 4. long: 8 bytes (64 bits), Must append 'L' or 'l' at the end
        long worldPopulation = 8100000000L;
        System.out.println("long value   : " + worldPopulation + " [Size: 8 bytes, Range: " + Long.MIN_VALUE + " to " + Long.MAX_VALUE + "]");

        // 5. float: 4 bytes (32 bits), Must append 'f' or 'F' at the end (stores 6-7 decimal digits)
        float collegeGpa = 8.75f;
        System.out.println("float value  : " + collegeGpa + " [Size: 4 bytes]");

        // 6. double: 8 bytes (64 bits), Default decimal type in Java (stores ~15 decimal digits)
        double targetAnnualPackage = 24.50; // in LPA
        System.out.println("double value : " + targetAnnualPackage + " LPA [Size: 8 bytes]");

        // 7. char: 2 bytes (16 bits), Stores a single Unicode character using single quotes ''
        char grade = 'A';
        char unicodeHeart = '\u2764'; // Unicode support
        System.out.println("char value   : " + grade + " and Unicode symbol: " + unicodeHeart + " [Size: 2 bytes]");

        // 8. boolean: 1 bit, Stores only true or false
        boolean isSdePlaced = true;
        System.out.println("boolean value: " + isSdePlaced + " [Size: 1 bit]");


        System.out.println("\n========== 2. DEFAULT VALUES OF VARIABLES ==========");
        // Local variables inside methods MUST be initialized before use, otherwise compiler gives error.
        // Static/Instance variables automatically get default values:
        System.out.println("Default int     : " + defaultInt);       // 0
        System.out.println("Default double  : " + defaultDouble);    // 0.0
        System.out.println("Default boolean : " + defaultBoolean);   // false
        System.out.println("Default String  : " + defaultString);    // null (reference type)


        System.out.println("\n========== 3. PRIMITIVE VS REFERENCE TYPES ==========");
        // Primitive: Stores actual value directly
        int num1 = 100;
        int num2 = num1; // Copy of value is made
        num2 = 200;      // Changing num2 does NOT change num1
        System.out.println("num1: " + num1 + " (unchanged), num2: " + num2);

        // Reference: Stores memory address pointing to the object on the heap
        String developerName = "Ankit";
        System.out.println("Reference variable pointing to String in Heap: " + developerName);
    }
}

/*
Output :

========== 1. THE 8 PRIMITIVE DATA TYPES ==========
byte value   : 21 [Size: 1 byte, Range: -128 to 127]
short value  : 2026 [Size: 2 bytes, Range: -32768 to 32767]
int value    : 1500000 [Size: 4 bytes, Range: -2147483648 to 2147483647]
long value   : 8100000000 [Size: 8 bytes, Range: -9223372036854775808 to 9223372036854775807]
float value  : 8.75 [Size: 4 bytes]
double value : 24.5 LPA [Size: 8 bytes]
char value   : A and Unicode symbol: ❤ [Size: 2 bytes]
boolean value: true [Size: 1 bit]

========== 2. DEFAULT VALUES OF VARIABLES ==========
Default int     : 0
Default double  : 0.0
Default boolean : false
Default String  : null

========== 3. PRIMITIVE VS REFERENCE TYPES ==========
num1: 100 (unchanged), num2: 200
Reference variable pointing to String in Heap: Ankit
*/
