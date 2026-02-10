public class StringtoInteger {
    public static void main(String[] args) {
        String str = "1234";
        System.out.println(str.getClass().getSimpleName());
        Integer val = Integer.parseInt(str);
        System.out.println(val.getClass().getSimpleName());
    }
    
}


// How to convert String into Integer
// In Java, there is no built-in function like JavaScript's typeof to directly identify the datatype of a variable at runtime for primitives or Strings. Java is a statically typed language, which means the type of each variable is known at compile time — so typeof isn't needed or available in the same way as in JavaScript.
// However, you can achieve similar behavior using:

// ✅ Option 1: Use getClass() (for Objects only)
// String str = "1234";
// System.out.println(str.getClass().getSimpleName());  // Output: String
// This works only for non-primitive objects, like String, Integer, Double, etc.

// If you use wrapper classes:
// Object val = 1234;  // Autoboxes to Integer
// System.out.println(val.getClass().getSimpleName());  // Output: Integer
// 🚫Does Not Work for Primitives:
// int num = 5;
// // num.getClass(); ❌ Not allowed — primitive types don't have methods
// ✅ Option 2: Wrap Primitives in Objects
// If you want to detect types for values that could be primitive or object, store them as Object:


// public class Main {
//     public static void main(String[] args) {
//         Object val = 12.34;
//         System.out.println("Type: " + val.getClass().getSimpleName());  // Output: Double
//     }
// }


// ✅ Conclusion:
// Java does not have typeof.
// Use .getClass().getSimpleName() for object types.
// For primitives, box them into Object first.


