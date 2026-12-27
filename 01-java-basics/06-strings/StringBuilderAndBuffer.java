/*
 ============================================================================
  Topic: StringBuilder vs StringBuffer in Java
 ============================================================================

 Why do we need StringBuilder and StringBuffer?
 - String is IMMUTABLE. Concatenating strings repeatedly (e.g., inside loops)
   creates unnecessary garbage objects on the Heap.
 - StringBuilder and StringBuffer are MUTABLE. You can modify characters,
   append, insert, and delete without creating new objects in memory.

 Difference between String, StringBuilder, and StringBuffer:
 1. String: Immutable, Thread-safe (by nature of immutability).
 2. StringBuffer (Java 1.0): Mutable, Thread-Safe (all methods are synchronized), slower.
 3. StringBuilder (Java 1.5): Mutable, NOT Thread-Safe (not synchronized), fastest.
    Use StringBuilder whenever single-threaded string modification is needed.
*/

public class StringBuilderAndBuffer {

    public static void main(String[] args) {

        System.out.println("========== 1. STRINGBUILDER (MUTABLE & FAST) ==========");
        StringBuilder sb = new StringBuilder("Java");

        // 1. append(): Adds text to the end of the existing buffer
        sb.append(" Fundamentals");
        System.out.println("After append : " + sb);

        // 2. insert(): Inserts text at a specific index
        sb.insert(4, " 17+");
        System.out.println("After insert : " + sb);

        // 3. replace(): Replaces characters in range [start, end)
        sb.replace(0, 4, "Core Java");
        System.out.println("After replace: " + sb);

        // 4. delete(): Removes characters in range [start, end)
        sb.delete(9, 13);
        System.out.println("After delete : " + sb);

        // 5. reverse(): Reverses the characters in place (popular coding question!)
        StringBuilder palindromeCheck = new StringBuilder("radar");
        String original = palindromeCheck.toString();
        String reversed = palindromeCheck.reverse().toString();
        System.out.println("Original: " + original + ", Reversed: " + reversed + 
                           " -> Is Palindrome: " + original.equals(reversed));


        System.out.println("\n========== 2. STRINGBUFFER (THREAD-SAFE & SYNCHRONIZED) ==========");
        StringBuffer sBuffer = new StringBuffer("ThreadSafe");
        sBuffer.append(" Buffer");
        System.out.println("StringBuffer result: " + sBuffer);


        System.out.println("\n========== 3. PERFORMANCE COMPARISON IN LOOPS ==========");
        // String in loop creates 10,000 throwaway objects in Heap!
        // StringBuilder modifies the same internal char array dynamically.
        long startTime = System.currentTimeMillis();
        StringBuilder fastBuilder = new StringBuilder();
        for (int i = 0; i < 50000; i++) {
            fastBuilder.append("A");
        }
        long duration = System.currentTimeMillis() - startTime;
        System.out.println("50,000 appends with StringBuilder took: " + duration + " ms");
    }
}

/*
Output :

========== 1. STRINGBUILDER (MUTABLE & FAST) ==========
After append : Java Fundamentals
After insert : Java 17+ Fundamentals
After replace: Core Java 17+ Fundamentals
After delete : Core Java Fundamentals
Original: radar, Reversed: radar -> Is Palindrome: true

========== 2. STRINGBUFFER (THREAD-SAFE & SYNCHRONIZED) ==========
StringBuffer result: ThreadSafe Buffer

========== 3. PERFORMANCE COMPARISON IN LOOPS ==========
50,000 appends with StringBuilder took: 2 ms
*/
