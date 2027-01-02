
/*
 ============================================================================
 Topic: Methods and Pass-by-Value in Java
 ============================================================================
 
 1. WHAT IS A METHOD?
 - A method is a reusable block of code that performs a specific task.
 - It helps in code reusability, readability and modularity.
 - Instead of writing the same code repeatedly, we create a method and call it.

 2. METHOD SYNTAX:
   access_modifier static return_type methodName(parameters) {
       // Statements
       return value;
   }

 - Access Modifier: Controls where a method can be accessed.
 - static: Means the method belongs to the class, not an individual object.
 - Return Type: Specifies the type of value returned (int, String, double, void).
 - Method Name: Name used to call the method.
 - Parameters: Variables that receive input.
 - Return: Sends a result back to the calling method.
 - void: Means the method does not return a value.

 3. PARAMETERS VS ARGUMENTS:
 - Parameters are variables declared in the method definition.
 - Arguments are actual values passed during the method call.
   Example: add(int a, int b) -> a and b are parameters.
            add(10, 20)       -> 10 and 20 are arguments.

 4. STATIC VS INSTANCE METHODS:
 - Static Method: Belongs to the class. No object is required.
   Call using: ClassName.methodName()
 - Instance Method: Belongs to an object. An object is required.
   Call using: objectName.methodName()

 5. METHOD OVERLOADING:
 - Multiple methods can have the same name but different parameter lists.
 - Parameters can differ in number, type or order.
 - Java decides which method to call at compile time.
 - This is called compile-time polymorphism.
 - Changing only the return type does NOT create method overloading.

 6. VARARGS (VARIABLE ARGUMENTS):
 - Allows a method to accept zero, one or multiple arguments.
 - Syntax: int... numbers
 - Java handles varargs as an array inside the method.
 - Only one varargs parameter is allowed, and it must be last.

 7. PASS-BY-VALUE:
 - Java is ALWAYS pass-by-value.
 - It passes a copy of the argument's value to a method.

 A. PRIMITIVE TYPES:
 - A copy of the actual value is passed.
 - Changing the local parameter does not change the original variable.

 B. OBJECT REFERENCES:
 - A copy of the object reference is passed, NOT the original reference variable.
 - Both references initially point to the same Heap object.
 - Modifying the object's contents affects the original object.
 - Reassigning the local reference to another object does NOT change
   the caller's reference.

 IMPORTANT:
 - Modifying an object and reassigning a reference are two different things.
 - Java does not support pass-by-reference. 

 Pass by Reference : Pass by reference is a method of passing arguments to a function where the method receives a reference to the original variable rather than a separate copy.
 This means changes made inside the method can directly affect the original variable.
*/

// =========================================================================
// CLASS DEFINITION
// =========================================================================
public class MethodBasics {

    // 1. STATIC METHOD
    // Static methods belong to the class. We can call them without an object.
    // int is the return type, meaning this method returns an integer.
    public static int add(int a, int b) {
        return a + b;
    }

    // 2. INSTANCE METHOD
    // Instance methods belong to objects. We need an object to call them.
    // void means this method performs a task but returns no value.
    public void greet(String name) {
        System.out.println("Hello, " + name + "! Welcome to Java.");
    }

    // 3. METHOD OVERLOADING
    // Same method name, but different parameter lists.
    // Java selects the appropriate method based on the supplied arguments.

    // Accepts two double values.
    public static double add(double a, double b) {
        return a + b;
    }

    // Accepts three integer values.
    public static int add(int a, int b, int c) {
        return a + b + c;
    }

    // 4. VARARGS
    // int... numbers allows us to pass any number of integers.
    // Internally, Java handles these arguments as an integer array.
    public static int sum(int... numbers) {
        int total = 0;
        for (int number : numbers) {
            total += number;
        }
        return total;
    }

    // 5. PASS-BY-VALUE WITH PRIMITIVE
    // Java passes a COPY of the original integer value.
    // Changing 'number' does not change the original variable in main().
    public static void changeNumber(int number) {
        number = number + 100;
        System.out.println("Inside method: " + number);
    }

    // 6. MODIFYING AN OBJECT (ARRAY)
    // Java passes a COPY of the array reference.
    // Both 'marks' and 'numbers' point to the same array object in Heap.
    // Therefore, modifying an array element affects the original array.
    public static void changeArray(int[] numbers) {
        numbers[0] = 999;
    }

    // 7. REASSIGNING AN OBJECT REFERENCE
    // 'numbers' initially receives a COPY of the reference stored in marks.
    // A new array is created, and only the local reference is reassigned.
    // The original reference in main() still points to the old array.
    public static void replaceArray(int[] numbers) {
        numbers = new int[]{11, 22, 33};
    }

    // =========================================================================
    // MAIN METHOD: PROGRAM EXECUTION STARTS HERE
    // =========================================================================
    public static void main(String[] args) {

        // 1. CALLING STATIC AND INSTANCE METHODS
        System.out.println("===== STATIC AND INSTANCE METHODS =====");

        // Static method: No object required.
        int result = add(10, 20);
        System.out.println("Addition: " + result);

        // Instance method: Create an object first.
        MethodBasics obj = new MethodBasics();
        obj.greet("Ankit");

        // 2. METHOD OVERLOADING
        System.out.println("\n===== METHOD OVERLOADING =====");
        System.out.println("Two integers: " + add(10, 20));
        System.out.println("Two doubles: " + add(2.5, 4.5));
        System.out.println("Three integers: " + add(10, 20, 30));

        // 3. VARARGS
        System.out.println("\n===== VARARGS =====");
        System.out.println("Sum of 5 numbers: " + sum(1, 2, 3, 4, 5));
        System.out.println("Sum of 2 numbers: " + sum(10, 20));
        System.out.println("Sum of 0 numbers: " + sum());

        // 4. PASS-BY-VALUE WITH PRIMITIVE
        System.out.println("\n===== PRIMITIVE PASS-BY-VALUE =====");
        int originalNumber = 50;
        changeNumber(originalNumber); // The original variable remains 50, to store a altered value, i need to store it somewhere or reassign it to the originalNumber (for modification)
        // The original variable remains 50 because only its value was copied.
        System.out.println("Outside method: " + originalNumber);

        // 5. MODIFYING AN ARRAY OBJECT
        System.out.println("\n===== MODIFYING ARRAY =====");
        int[] marks = {10, 20, 30};
        changeArray(marks);
        // Both references point to the same array object.
        // Therefore, the original array's first element becomes 999.
        System.out.println("After changing array: " + marks[0]);

        // 6. REASSIGNING AN ARRAY REFERENCE
        System.out.println("\n===== REASSIGNING ARRAY REFERENCE =====");
        replaceArray(marks);
        // Only the local reference inside replaceArray() was reassigned.
        // The original 'marks' reference still points to {999, 20, 30}.
        System.out.println("After replacing array: " + marks[0]);
    }
}

/*
 ============================================================================
 EXPECTED OUTPUT
 ============================================================================
 
 ===== STATIC AND INSTANCE METHODS =====
 Addition: 30
 Hello, Ankit! Welcome to Java.

 ===== METHOD OVERLOADING =====
 Two integers: 30
 Two doubles: 7.0
 Three integers: 60

 ===== VARARGS =====
 Sum of 5 numbers: 15
 Sum of 2 numbers: 30
 Sum of 0 numbers: 0

 ===== PRIMITIVE PASS-BY-VALUE =====
 Inside method: 150
 Outside method: 50

 ===== MODIFYING ARRAY =====
 After changing array: 999

 ===== REASSIGNING ARRAY REFERENCE =====
 After replacing array: 999

 ============================================================================
 IMPORTANT INTERVIEW TAKEAWAY
 ============================================================================
 Java ALWAYS uses pass-by-value.
 For primitives, a copy of the actual value is passed.
 For objects, a copy of the reference is passed.
 Modifying the object can affect the original object.
 Reassigning the copied reference does not affect the caller's reference.
 ============================================================================
*/ 
```
