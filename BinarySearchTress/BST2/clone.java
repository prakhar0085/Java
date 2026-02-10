import java.util.Arrays;

public class clone {
    public static void main(String[] args) {
        int arr[] = {2  , 5 ,1 ,4 ,6 };
        int arr2[] = arr.clone();
        System.out.println(Arrays.toString(arr2));

        int arr3[] = new int[arr.length];
        for(int i = 0 ; i < arr.length; i++){
            arr3[i] = arr[i];
        }

        for(int i = 0 ; i < arr3.length ; i++){
            System.out.print(arr3[i] + " ");
        }
    }
    
}



// import java.util.Arrays;  // Add this import

// public class xx {
//     public static void main(String[] args) {
//         int arr[] = {2, 5, 1, 4, 6};
//         int arr2[] = arr.clone();
//         System.out.println(Arrays.toString(arr2));
//     }
// }
// Output:
// [2, 5, 1, 4, 6]
// About clone() method:
// The clone() method creates a shallow copy of the array:

// For primitive arrays (like int[]), it creates a completely independent copy
// Changes to arr2 won't affect arr and vice versa
// All elements are copied to the new array

// Shallow Copy
// A shallow copy creates a new object, but the contents inside still reference the same memory locations as the original.
// Deep Copy
// A deep copy creates a new object AND also creates new copies of all the objects inside it.
// Examples:
// 1. Primitive Arrays (like int[])
// javaint[] arr1 = {1, 2, 3};
// int[] arr2 = arr1.clone(); // Shallow copy

// arr2[0] = 99;
// System.out.println(Arrays.toString(arr1)); // [1, 2, 3] - unchanged
// System.out.println(Arrays.toString(arr2)); // [99, 2, 3] - changed
// For primitive arrays, shallow copy works like deep copy because primitives are stored by value, not reference.
// 2. Object Arrays (where shallow vs deep matters)
// javaclass Person {
//     String name;
//     Person(String name) { this.name = name; }
// }

// Person[] people1 = {new Person("Alice"), new Person("Bob")};
// Person[] people2 = people1.clone(); // Shallow copy

// // The arrays are different, but they contain references to the SAME Person objects
// people2[0].name = "Charlie";

// System.out.println(people1[0].name); // "Charlie" - CHANGED!
// System.out.println(people2[0].name); // "Charlie" - CHANGED!
// Visual Representation:
// Shallow Copy:
// arr1 ──┐
//        ├──► [Person@123, Person@456]
// arr2 ──┘
// Both arrays point to the same Person objects in memory.
// Deep Copy (if we had one):
// arr1 ──► [Person@123, Person@456]

// arr2 ──► [Person@789, Person@101]  // New Person objects
// Each array would have its own Person objects.
// Key Takeaway:

// Shallow copy: Copies the container, but not the contents
// Deep copy: Copies both the container AND creates new copies of all contents

// For your int[] example, since integers are primitives, the shallow copy from clone() gives you completely independent arrays, which is exactly what you want!
