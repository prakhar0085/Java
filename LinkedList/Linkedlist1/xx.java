// import java.util.*;
// public class xx {
//     public static ArrayList<Integer> remove(int arr[]){
//         ArrayList<Integer> list = new ArrayList<>();
//         HashMap<Integer , Boolean> map = new HashMap<>();
//         int curr = arr[0];
//         map.put(curr , true);
//         list.add(curr);

//         for(int i = 1 ; i < arr.length ; i++){
//             if(map.containsKey(arr[i])){
//                 continue;
//             }else{
//                 curr = arr[i];
//                 map.put(curr , true);
//                 list.add(curr);
//             }
//         }
//         return list;



//     }
//     public static void main(String[] args) {
//         int arr[] = {1 , 1, 3 ,4};
//         System.out.println(remove(arr));
//     }
    
// }




import java.util.*;
public class xx {
    public static void oddEven(int nums[]){
        ArrayList<Integer> even = new ArrayList<>();
        ArrayList<Integer> odd = new ArrayList<>();
        for(int num : nums){
            if(num % 2 == 0){
                even.add(num);
            }else{
                odd.add(num);
            }
        }

        int idx = 0;
        for(int num : even){
            nums[idx++] = num;
        }
        for(int num : odd){
            nums[idx++] = num;
        }
    }



    public static void main(String[] args) {
        int nums[] = {17 , 15 , 8 , 9, 2 ,4 , 6};
         oddEven(nums);
        //  System.out.println(Arrays.toString(nums));
        for(int i = 0 ; i< nums.length ; i++){
            System.out.print(nums[i] + " ");
        }

       
    }
    
}


//........................................................................................
// Difference Between For Loop and Enhanced For Loop
// 1. Traditional For Loop
// javafor (initialization; condition; increment/decrement) {
//     // code
// }
// Example:
// javaint[] arr = {10, 20, 30, 40, 50};

// for (int i = 0; i < arr.length; i++) {
//     System.out.println(arr[i]);
// }

// 2. Enhanced For Loop (For-Each Loop)
// javafor (dataType variable : array/collection) {
//     // code
// }
// Example:
// javaint[] arr = {10, 20, 30, 40, 50};

// for (int num : arr) {
//     System.out.println(num);
// }

// Key Differences:
// FeatureTraditional For LoopEnhanced For LoopIndex Access✅ Yes - i variable available❌ No - only element accessModification✅ Can modify array elements❌ Cannot modify (only reads)Direction✅ Can go forward/backward❌ Only forwardSkip Elements✅ Can skip (i += 2)❌ Goes through allSyntaxMore codeLess code (simpler)PerformanceSameSameWhen to UseNeed index or modificationJust reading elements

// Detailed Examples:
// 1. Accessing Index (Traditional wins)
// javaint[] arr = {10, 20, 30, 40};

// // Traditional - CAN access index
// for (int i = 0; i < arr.length; i++) {
//     System.out.println("Index " + i + ": " + arr[i]);
// }
// // Output: Index 0: 10, Index 1: 20...

// // Enhanced - CANNOT access index
// for (int num : arr) {
//     System.out.println(num);  // No index info!
// }

// 2. Modifying Array (Traditional wins)
// javaint[] arr = {1, 2, 3, 4, 5};

// // Traditional - CAN modify
// for (int i = 0; i < arr.length; i++) {
//     arr[i] = arr[i] * 2;  // Modifies original array ✅
// }
// // arr is now {2, 4, 6, 8, 10}

// // Enhanced - CANNOT modify original
// for (int num : arr) {
//     num = num * 2;  // Only modifies 'num', NOT array ❌
// }
// // arr remains unchanged!

// 3. Reverse Iteration (Traditional wins)
// javaint[] arr = {10, 20, 30, 40};

// // Traditional - Can go backward
// for (int i = arr.length - 1; i >= 0; i--) {
//     System.out.println(arr[i]);
// }
// // Output: 40, 30, 20, 10

// // Enhanced - CANNOT go backward
// for (int num : arr) {
//     System.out.println(num);  // Always forward only
// }
// // Output: 10, 20, 30, 40

// 4. Skip Elements (Traditional wins)
// javaint[] arr = {10, 20, 30, 40, 50, 60};

// // Traditional - Can skip
// for (int i = 0; i < arr.length; i += 2) {
//     System.out.println(arr[i]);  // Every 2nd element
// }
// // Output: 10, 30, 50

// // Enhanced - CANNOT skip
// for (int num : arr) {
//     System.out.println(num);  // Goes through ALL
// }
// // Output: 10, 20, 30, 40, 50, 60

// 5. Simple Reading (Enhanced wins - cleaner)
// javaString[] names = {"Ram", "Shyam", "Mohan"};

// // Traditional - More code
// for (int i = 0; i < names.length; i++) {
//     System.out.println(names[i]);
// }

// // Enhanced - Cleaner! ✅
// for (String name : names) {
//     System.out.println(name);
// }

// 6. With Collections (Both work, Enhanced is cleaner)
// javaArrayList<Integer> list = new ArrayList<>();
// list.add(10);
// list.add(20);
// list.add(30);

// // Traditional
// for (int i = 0; i < list.size(); i++) {
//     System.out.println(list.get(i));
// }

// // Enhanced - Cleaner ✅
// for (int num : list) {
//     System.out.println(num);
// }

// 7. Nested Loops (Traditional better for control)
// javaint[][] matrix = {{1, 2}, {3, 4}, {5, 6}};

// // Traditional - Full control
// for (int i = 0; i < matrix.length; i++) {
//     for (int j = 0; j < matrix[i].length; j++) {
//         System.out.print(matrix[i][j] + " ");
//     }
//     System.out.println();
// }

// // Enhanced - Simpler but less control
// for (int[] row : matrix) {
//     for (int num : row) {
//         System.out.print(num + " ");
//     }
//     System.out.println();
// }

// When to Use What?
// Use Traditional For Loop when:

// ✅ Need to know the index
// ✅ Need to modify array elements
// ✅ Want to go backward or skip elements
// ✅ Need to iterate partially (not full array)
// ✅ Working with multiple arrays at once

// java// Example: Swap elements
// for (int i = 0; i < arr.length / 2; i++) {
//     int temp = arr[i];
//     arr[i] = arr[arr.length - 1 - i];
//     arr[arr.length - 1 - i] = temp;
// }
// Use Enhanced For Loop when:

// ✅ Just reading/printing elements
// ✅ Want cleaner, simpler code
// ✅ Iterating through entire array/collection
// ✅ Don't need index

// java// Example: Sum all elements
// int sum = 0;
// for (int num : arr) {
//     sum += num;
// }

// Important Note:
// Enhanced for loop creates a copy of the element, so modifying it doesn't affect the original:
// javaint[] arr = {1, 2, 3};

// for (int num : arr) {
//     num = 100;  // Only changes 'num', not arr[i]
// }

// System.out.println(Arrays.toString(arr));
// // Output: [1, 2, 3] - unchanged!

// Summary:
// Traditional For Loop = More power, more control 💪
// Enhanced For Loop = Simpler, cleaner code ✨


//..............................................................................................................
// Garbage Collector in Java
// The Garbage Collector (GC) is an automatic memory management system in Java that frees up memory by removing objects that are no longer in use.
// What does it do?

// Automatically deletes unused objects from heap memory
// Prevents memory leaks
// Frees developers from manual memory management (unlike C/C++)

// How it works:
// 1. Object becomes eligible for GC when:

// No references point to it
// All references are null
// Object is out of scope

// public class GCExample {
//     public static void main(String[] args) {
        
//         // Object created
//         String str = new String("Hello");
        
//         // Object eligible for GC (no reference)
//         str = null;
        
//         // Another example
//         Student s1 = new Student("John");
//         Student s2 = new Student("Jane");
        
//         s1 = s2;  // First object "John" is now eligible for GC
//     }
// }
// 2. How GC identifies unused objects:
// Uses Mark and Sweep Algorithm:

// Mark: Identifies which objects are reachable (still in use)
// Sweep: Removes unreachable objects

// Requesting Garbage Collection:
// java// Request GC (not guaranteed to run immediately)
// System.gc();

// // Or
// Runtime.getRuntime().gc();
// ⚠️ Note: These are just requests. JVM decides when to actually run GC.
// finalize() Method:
// Called by GC just before destroying an object (deprecated in Java 9+):
// javapublic class Test {
//     @Override
//     protected void finalize() throws Throwable {
//         System.out.println("Object is being garbage collected");
//     }
    
//     public static void main(String[] args) {
//         Test t1 = new Test();
//         Test t2 = new Test();
        
//         t1 = null;
//         t2 = null;
        
//         System.gc();  // Request GC
//     }
// }
// Types of Garbage Collectors:

// Serial GC: Single-threaded, simple
// Parallel GC: Multiple threads, faster
// CMS (Concurrent Mark Sweep): Low pause times
// G1 GC (Garbage First): Default in Java 9+, balanced performance
// ZGC: Ultra-low latency (Java 11+)

// Memory Areas:
// Java heap is divided into:

// Young Generation (new objects)

// Eden Space
// Survivor Spaces (S0, S1)


// Old Generation (long-lived objects)

// Heap Memory
// ├── Young Generation
// │   ├── Eden Space (new objects created here)
// │   ├── Survivor 0
// │   └── Survivor 1
// └── Old Generation (objects that survived multiple GC cycles)
// Advantages:
// ✅ Automatic - No manual memory management
// ✅ Prevents memory leaks - Removes unused objects
// ✅ Prevents dangling pointers - No invalid references
// ✅ Efficiency - Developers focus on logic, not memory
// Disadvantages:
// ❌ Unpredictable timing - Can't control exactly when it runs
// ❌ Performance overhead - Uses CPU cycles
// ❌ Pause times - Can cause brief application pauses (STW - Stop The World events)
// Key Points:

// GC runs automatically in the background
// You cannot force it to run immediately
// Only objects on the heap are garbage collected (not local variables on stack)
// Good practice: Set objects to null when done to help GC

// The Garbage Collector is one of Java's most powerful features, making memory management much easier compared to languages like C/C++!