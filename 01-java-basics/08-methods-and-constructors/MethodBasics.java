/*
 ============================================================================
  Topic: Methods and Pass-by-Value in Java
 ============================================================================

 What is a Method?
 - A block of code or collection of statements grouped together to perform
   a specific task.
 - Promotes code reusability, modularity, and readability (DRY: Don't Repeat Yourself).

 Method Anatomy:
   [access_modifier] [static] [return_type] methodName([parameter_list]) {
       // body
       return value; // if return_type is not void
   }

 Crucial Java Interview Concept: PASS-BY-VALUE
 - Java is STRICTLY pass-by-value for EVERYTHING.
 - For Primitives: A direct copy of the value is passed into the method.
   The original variable in the caller remains completely UNCHANGED.
 - For Object References: A copy of the reference (memory address) is passed.
   Mutating the object via the reference alters the object on the Heap.
   However, reassigning the reference to a new object inside the method does NOT
   affect the caller's reference.
*/

public class MethodBasics {

    // 1. Static Method: Can be invoked directly without creating an object
    public static int add(int a, int b) {
        return a + b;
    }

    // 2. Instance Method: Requires creating an object of MethodBasics to invoke
    public void printWelcome(String name) {
        System.out.println("Welcome to Java Fundamentals, " + name + "!");
    }

    // 3. Method Overloading: Same method name, different parameter lists
    public static double add(double a, double b) {
        return a + b;
    }

    public static int add(int a, int b, int c) {
        return a + b + c;
    }

    // 4. Variable Arguments (Varargs): Accepts 0, 1, or many arguments as an array
    public static int calculateTotalSum(int... numbers) {
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return sum;
    }

    // Demonstrating Pass-by-Value with Primitive Type
    public static void attemptToModifyPrimitive(int num) {
        num = num + 100; // Modifies only the local copy in method stack frame
    }

    // Demonstrating Pass-by-Value with Object Reference (Array)
    public static void modifyArrayElement(int[] arr) {
        arr[0] = 999; // Mutates the actual object on Heap using the copied reference
    }

    public static void attemptToReassignArray(int[] arr) {
        arr = new int[]{11, 22, 33}; // Reassigns only the local reference copy
    }

    public static void main(String[] args) {

        System.out.println("========== 1. CALLING STATIC & INSTANCE METHODS ==========");
        // Calling static method directly
        int sum2 = add(10, 20);
        System.out.println("Static add(10, 20): " + sum2);

        // Calling instance method via object
        MethodBasics demo = new MethodBasics();
        demo.printWelcome("Ankit");


        System.out.println("\n========== 2. METHOD OVERLOADING & VARARGS ==========");
        System.out.println("add(10, 20, 30) (Overloaded int)    : " + add(10, 20, 30));
        System.out.println("add(2.5, 4.5)   (Overloaded double) : " + add(2.5, 4.5));
        System.out.println("calculateTotalSum(1, 2, 3, 4, 5)    : " + calculateTotalSum(1, 2, 3, 4, 5));


        System.out.println("\n========== 3. JAVA IS STRICTLY PASS-BY-VALUE ==========");
        
        //* Case A: Primitives (Copy of value passed)
        int originalNumber = 50;
        attemptToModifyPrimitive(originalNumber);
        System.out.println("Primitive after method call: " + originalNumber + " (Unchanged!)");

        //* Case B: Mutating an Object (Array element modified on Heap)
        int[] scores = {10, 20, 30};
        modifyArrayElement(scores);
        System.out.println("scores[0] after modifyArrayElement(): " + scores[0] + " (Mutated on Heap!)");

        //* Case C: Reassigning an Object Reference inside method
        attemptToReassignArray(scores);
        System.out.println("scores[0] after attemptToReassignArray(): " + scores[0] + " (Still 999! Reassignment was local)");
    }
}

/*
Output :

========== 1. CALLING STATIC & INSTANCE METHODS ==========
Static add(10, 20): 30
Welcome to Java Fundamentals, Ankit!

========== 2. METHOD OVERLOADING & VARARGS ==========
add(10, 20, 30) (Overloaded int)    : 60
add(2.5, 4.5)   (Overloaded double) : 7.0
calculateTotalSum(1, 2, 3, 4, 5)    : 15

========== 3. JAVA IS STRICTLY PASS-BY-VALUE ==========
Primitive after method call: 50 (Unchanged!)
scores[0] after modifyArrayElement(): 999 (Mutated on Heap!)
scores[0] after attemptToReassignArray(): 999 (Still 999! Reassignment was local)
*/
