
//Using Arraylist
import java.util.ArrayList;
class implementation{
    static class Stack{
        static ArrayList<Integer> list = new ArrayList<>();
        public static boolean isEmpty(){
            return list.size() == 0;
        } 

        // push
        public static void push(int data){
            list.add(data);
        }

        //pop
        public static int pop(){
            //cornes case
            if(isEmpty()){
                return -1;
            }
            int top = list.get(list.size() -1);
            list.remove(list.size() - 1);
            return top;
        }

        //peak
        public static int peek(){
            if(isEmpty()){
                return -1;
            }
            return list.get(list.size() - 1);
        }


    }
    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);

        while(!s.isEmpty()){
            System.out.println(s.peek());
            s.pop();
        }

        
    }
} 


// Why Stack Object, Not Implementation Object?
// Stack is the Functional Class: The Stack class contains all the methods you actually want to use (push, pop, peek, isEmpty). 
// The implementation class is just a container/wrapper class.Nested Class Structure: 
// Since Stack is declared as a static class inside implementation, 
// you can create Stack objects directly without needing an implementation object first.
// Design Intent: The Stack class represents the data structure you want to work with. 
// The implementation class is just organizational - it groups related code together.

// However, There's Actually an Issue in Your Code
// Your current code has a problem. You're creating a Stack object but all your methods are static, 
// which means they belong to the class itself, not to individual objects. This creates a contradiction:

// Stack s = new Stack();  // Creating an object
// s.push(1);             // But calling static methods through the object

// Two Better Approaches:
// Approach 1: Keep Everything Static (No Object Creation)

// public static void main(String[] args) {
//     // No object creation needed
//     Stack.push(1);
//     Stack.push(2);
//     Stack.push(3);
    
//     while(!Stack.isEmpty()){
//         System.out.println(Stack.peek());
//         Stack.pop();
//     }
// }

// Approach 2: Make Methods Non-Static (Multiple Stack Objects)
// static class Stack{
//     ArrayList<Integer> list = new ArrayList<>();  // Remove static
    
//     public boolean isEmpty(){           // Remove static
//         return list.size() == 0;
//     }
    
//     public void push(int data){        // Remove static
//         list.add(data);
//     }
    
//     public int pop(){                  // Remove static
//         if(isEmpty()){
//             return -1;
//         }
//         int top = list.get(list.size() -1);
//         list.remove(list.size() - 1);
//         return top;
//     }
    
//     public int peek(){                 // Remove static
//         if(isEmpty()){
//             return -1;
//         }
//         return list.get(list.size() - 1);
//     }
// }



// It Works, But It's Problematic
// Your current approach will compile and run correctly, but it has significant design issues:
// What Actually Happens:
// javaStack s = new Stack();  // Creates an object
// s.push(1);             // Calls static method through object reference
// s.push(2);             // Calls static method through object reference
// Even though you're calling s.push(1), Java internally converts this to Stack.push(1) because the method is static.
// The Problems:

// 1. Shared State Across All Objects------------
// javaStack s1 = new Stack();
// Stack s2 = new Stack();

// s1.push(1);
// s2.push(2);

// System.out.println(s1.peek()); // Prints 2, not 1!
// System.out.println(s2.peek()); // Prints 2
// Both s1 and s2 share the same static ArrayList<Integer> list, so they're not independent stacks!

// 2. Misleading Code--------------
// javaStack s = new Stack();
// s.push(1);  // Looks like you're using object 's', but you're not
// This is confusing because it appears you're working with the object s, but you're actually working with the class-level static data.

// 3. IDE Warnings------------
// Most IDEs will show warnings like "Static method accessed through instance reference" because this is considered bad practice.
// A Real-World Example of the Problem:
// javapublic static void main(String[] args) {
//     Stack stack1 = new Stack();
//     Stack stack2 = new Stack();
    
//     stack1.push(10);
//     stack1.push(20);
    
//     stack2.push(100);
//     stack2.push(200);
    
//     System.out.println("Stack1 peek: " + stack1.peek()); // Prints 200 (not 20!)
//     System.out.println("Stack2 peek: " + stack2.peek()); // Prints 200
    
//     // Both stacks share the same data: [10, 20, 100, 200]
// }
// The Bottom Line:
// While your code works, it's semantically incorrect and potentially dangerous because:

// You think you have two separate stacks, but you actually have one shared stack
// It violates the principle of object-oriented design
// It can lead to bugs that are hard to debug

// Recommendation: Either use static methods with class-level calls (Stack.push(1)) or make everything non-static for true object-oriented behavior.