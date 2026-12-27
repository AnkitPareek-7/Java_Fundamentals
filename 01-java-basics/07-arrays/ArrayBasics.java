/*
 ============================================================================
  Topic: One-Dimensional Arrays in Java
 ============================================================================

 What is an Array?
 - An array is a collection of similar types of elements stored in CONTIGUOUS
   memory locations.
 - Arrays in Java are treated as OBJECTS and stored on the Heap.
 - Fixed size: Once an array is instantiated, its length CANNOT be changed.
 - Zero-indexed: Indices run from 0 to (length - 1).

 Key characteristics:
 1. Type safety: Stores only declared data type elements.
 2. Direct access: O(1) time complexity to access any element by index.
 3. Default initialization: Numeric arrays default to 0, booleans to false, objects to null.
*/

import java.util.Arrays;

public class ArrayBasics {

    public static void main(String[] args) {

        System.out.println("========== 1. ARRAY DECLARATION & INITIALIZATION ==========");
        
        // Approach A: Declare with size, populate later
        int[] scores = new int[5]; // Elements automatically initialized to 0
        scores[0] = 85;
        scores[1] = 92;
        scores[2] = 78;
        scores[3] = 96;
        scores[4] = 89;

        // Approach B: Array literal (instantiate and initialize simultaneously)
        int[] primeNumbers = {2, 3, 5, 7, 11, 13};

        System.out.println("Array Length: " + scores.length);
        System.out.println("First Element: " + scores[0]);
        System.out.println("Last Element : " + scores[scores.length - 1]);


        System.out.println("\n========== 2. ARRAY TRAVERSAL ==========");
        
        // Using standard indexed for loop
        System.out.print("Standard for loop: ");
        for (int i = 0; i < scores.length; i++) {
            System.out.print(scores[i] + " ");
        }
        System.out.println();

        // Using enhanced for-each loop
        System.out.print("Enhanced for loop: ");
        for (int score : scores) {
            System.out.print(score + " ");
        }
        System.out.println();


        System.out.println("\n========== 3. COMMON OPERATIONS (MIN, MAX, SUM) ==========");
        int sum = 0;
        int max = scores[0];
        int min = scores[0];

        for (int score : scores) {
            sum += score;
            if (score > max) {
                max = score;
            }
            if (score < min) {
                min = score;
            }
        }
        double average = (double) sum / scores.length;

        System.out.println("Sum    : " + sum);
        System.out.println("Average: " + average);
        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);


        System.out.println("\n========== 4. JAVA.UTIL.ARRAYS HELPER METHODS ==========");
        int[] unsortedNumbers = {45, 12, 85, 32, 89, 39, 69, 44, 42, 1, 6, 8};

        // 1. Arrays.toString(): Pretty-prints array content directly
        System.out.println("Original: " + Arrays.toString(unsortedNumbers));

        // 2. Arrays.sort(): Sorts array in ascending order (Dual-Pivot Quicksort)
        Arrays.sort(unsortedNumbers);
        System.out.println("Sorted  : " + Arrays.toString(unsortedNumbers));

        // 3. Arrays.binarySearch(): Searches for target in sorted array (O(log n))
        int target = 44;
        int targetIndex = Arrays.binarySearch(unsortedNumbers, target);
        System.out.println("Found " + target + " at sorted index: " + targetIndex);

        // 4. Arrays.copyOf(): Creates a copy of specified length
        int[] firstThree = Arrays.copyOf(unsortedNumbers, 3);
        System.out.println("First 3 elements: " + Arrays.toString(firstThree));
    }
}

/*
Output :

========== 1. ARRAY DECLARATION & INITIALIZATION ==========
Array Length: 5
First Element: 85
Last Element : 89

========== 2. ARRAY TRAVERSAL ==========
Standard for loop: 85 92 78 96 89 
Enhanced for loop: 85 92 78 96 89 

========== 3. COMMON OPERATIONS (MIN, MAX, SUM) ==========
Sum    : 440
Average: 88.0
Maximum: 96
Minimum: 78

========== 4. JAVA.UTIL.ARRAYS HELPER METHODS ==========
Original: [45, 12, 85, 32, 89, 39, 69, 44, 42, 1, 6, 8]
Sorted  : [1, 6, 8, 12, 32, 39, 42, 44, 45, 69, 85, 89]
Found 44 at sorted index: 7
First 3 elements: [1, 6, 8]
*/
