/*
 ============================================================================
  Topic: Type Casting in Java
 ============================================================================

 What is Type Casting?
 - Type casting is assigning a value of one primitive data type to another type.

 Two Types of Casting:
 
 1. Widening Type Casting (Implicit / Automatic):
    - Converting a SMALLER data type to a LARGER data type.
    - No data loss. Handled automatically by the Java compiler.
    - Order: byte -> short -> char -> int -> long -> float -> double

 2. Narrowing Type Casting (Explicit / Manual):
    - Converting a LARGER data type to a SMALLER data type.
    - Must be done manually using parenthesis: (targetType) value.
    - Potential for data truncation / precision loss or integer overflow.
*/

public class TypeCasting {
    public static void main(String[] args){

        //* Case 1 : Widening Type Casting (Automatic / Safe)
        int myMarks = 8;
        double myDouble = myMarks;  // Automatic conversion: int (4 bytes) -> double (8 bytes)
        System.out.println("------ 1. Widening Type Casting --------");
        System.out.println("Int : " + myMarks + " --> Double : " + myDouble);
        
        char alphabet = 'A';
        int asciiValue = alphabet; // char (2 bytes) -> int (4 bytes) automatically converts to ASCII code
        System.out.println("Char: '" + alphabet + "' --> ASCII Int: " + asciiValue);

        //* Case 2 : Narrowing Type Casting (Manual / Potential Loss)
        double herMarks = 9.5;
        int herInt = (int) herMarks; // Manual conversion: fractional part .5 is truncated!
        System.out.println("\n------ 2. Narrowing Type Casting --------");
        System.out.println("Double : " + herMarks + " --> Int : " + herInt);

        int code = 66;
        char character = (char) code; // int -> char
        System.out.println("Int : " + code + " --> Char : '" + character + "'");

        //* Case 3 : Overflow during Narrowing Casting
        // byte range is -128 to 127
        int bigNumber = 130;
        byte byteNumber = (byte) bigNumber; // Wraps around due to 8-bit overflow: 130 - 256 = -126
        System.out.println("\n------ 3. Overflow during Narrowing --------");
        System.out.println("Original int: " + bigNumber + " --> Cast to byte: " + byteNumber);

        //* Case 4 : Automatic Type Promotion in Expressions
        byte a = 40;
        byte b = 50;
        // byte c = a * b; // COMPILE ERROR: (a * b) is automatically promoted to int!
        int result = a * b; // Java promotes byte/short/char to int during arithmetic operations
        System.out.println("\n------ 4. Type Promotion in Expressions --------");
        System.out.println("byte 40 * byte 50 promoted to int: " + result);
    }
}

/*
Output :

------ 1. Widening Type Casting --------
Int : 8 --> Double : 8.0
Char: 'A' --> ASCII Int: 65

------ 2. Narrowing Type Casting --------
Double : 9.5 --> Int : 9
Int : 66 --> Char : 'B'

------ 3. Overflow during Narrowing --------
Original int: 130 --> Cast to byte: -126

------ 4. Type Promotion in Expressions --------
byte 40 * byte 50 promoted to int: 2000
*/
