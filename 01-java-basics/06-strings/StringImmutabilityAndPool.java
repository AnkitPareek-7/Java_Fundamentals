/*
 ============================================================================
  Topic: String Immutability and String Constant Pool (SCP) in Java
 ============================================================================

 Why are Strings IMMUTABLE in Java?
 - "Immutable" means once a String object is created in memory, its content
   CANNOT be modified. Any modification creates a BRAND NEW String object.
 
 Reasons for Immutability:
 1. Security (handles DB connections, URLs, passwords safely)
 2. Synchronization / Thread Safety (multiple threads can read safely without locks)
 3. Memory Optimization (String Constant Pool allows multiple references to share one instance)
 4. HashCode Caching (ideal key for HashMap)

 "==" vs ".equals()":
 - "==" compares MEMORY ADDRESSES (references).
 - ".equals()" compares ACTUAL TEXT CONTENT.
*/

public class StringImmutabilityAndPool {

    public static void main(String[] args) {

        System.out.println("========== 1. STRING IMMUTABILITY DEMO ==========");
        String s1 = "Hello";
        s1.concat(" World"); // Modifying without reassigning
        System.out.println("After s1.concat(): " + s1); // Still "Hello"! Original object was not changed.

        // To keep the change, we must explicitly point a reference to the new object
        String s2 = s1.concat(" World");
        System.out.println("Reassigned s2   : " + s2); // "Hello World"


        System.out.println("\n========== 2. STRING CONSTANT POOL (SCP) VS HEAP ==========");
        // String Literals -> Stored in String Constant Pool (inside Heap) 
        // # A literal is a fixed value that you directly write in your program's source code.

        String str1 = "Java";
        String str2 = "Java"; // Points to the EXACT SAME object in SCP!

        // Using "new" keyword -> Forces creation of a NEW object outside SCP in general Heap
        String str3 = new String("Java");

        // Comparison using "==" (Compares Reference / Address)
        System.out.println("str1 == str2 (Both literals in SCP) : " + (str1 == str2)); // true! Same memory address
        System.out.println("str1 == str3 (SCP literal vs Heap)  : " + (str1 == str3)); // false! Different memory addresses

        // Comparison using ".equals()" (Compares Content)
        System.out.println("str1.equals(str3) (Content compare) : " + str1.equals(str3)); // true! Both contain "Java"


        System.out.println("\n========== 3. THE intern() METHOD ==========");
        // intern() puts the String into the SCP if not already present, or returns its SCP address
        String str4 = str3.intern();
        System.out.println("str1 == str3.intern() : " + (str1 == str4)); // true! Points to SCP instance
    }
}

/*
Output :

========== 1. STRING IMMUTABILITY DEMO ==========
After s1.concat(): Hello
Reassigned s2   : Hello World

========== 2. STRING CONSTANT POOL (SCP) VS HEAP ==========
str1 == str2 (Both literals in SCP) : true
str1 == str3 (SCP literal vs Heap)  : false
str1.equals(str3) (Content compare) : true

========== 3. THE intern() METHOD ==========
str1 == str3.intern() : true
*/
