import java.util.*;
public class  levelordertraversal{

    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    static class BinaryTree{
        static int idx = -1;
        public  static Node buildTree(int nodes[]){
            idx++;
            if(nodes[idx] == -1){
                return null;
            }

            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);

            return newNode;

        }

        public  static void levelOrder(Node root){
            if(root == null){
                return;
            }

            Queue<Node> q = new LinkedList<>();
            q.add(root);
            q.add(null);
            while(!q.isEmpty()){
                Node currNode = q.remove();
                if(currNode == null){
                    System.out.println();
                    if(q.isEmpty()){
                        break;
                    }
                    else{
                        q.add(null);
    
                    }
                     
                }
                else{
                    System.out.print(currNode.data + " ");
                    if(currNode.left != null){
                        q.add(currNode.left);
                    }
                    if(currNode.right != null){
                        q.add(currNode.right);
                    }
                }
            }

        }



        }
            public static void main(String[] args) {
                int nodes[] = {1 , 2, 4, -1 , -1 , 5 , -1 , -1 , 3 , -1 , 6 , -1 , -1};
                BinaryTree tree = new BinaryTree();
                Node root = tree.buildTree(nodes);
         
               tree.levelOrder(root);

    }
}



// public class levelordertraversal {

//     static class Node {
//         int data;
//         Node left;
//         Node right;

//         Node(int data) {
//             this.data = data;
//             this.left = null;
//             this.right = null;
//         }
//     }

//     static class BinaryTree {
//         private int idx = -1;  // Instance variable (not static)

//         // Non-static method
//         public Node buildTree(int nodes[]) {
//             idx++;
//             if (idx >= nodes.length || nodes[idx] == -1) {
//                 return null;
//             }

//             Node newNode = new Node(nodes[idx]);
//             newNode.left = buildTree(nodes);
//             newNode.right = buildTree(nodes);

//             return newNode;
//         }

//         // Non-static method
//         public void levelOrder(Node root) {
//             if (root == null) {
//                 return;
//             }

//             Queue<Node> q = new LinkedList<>();
//             q.add(root);
//             q.add(null);

//             while (!q.isEmpty()) {
//                 Node currNode = q.remove();
//                 if (currNode == null) {
//                     System.out.println();
//                     if (q.isEmpty()) {
//                         break;
//                     } else {
//                         q.add(null);
//                     }
//                 } else {
//                     System.out.print(currNode.data + " ");
//                     if (currNode.left != null) {
//                         q.add(currNode.left);
//                     }
//                     if (currNode.right != null) {
//                         q.add(currNode.right);
//                     }
//                 }
//             }
//         }
//     }

//     public static void main(String[] args) {
//         // First tree
//         System.out.println("First Tree:");
//         int nodes1[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
//         BinaryTree tree1 = new BinaryTree();  // New instance, fresh idx
//         Node root1 = tree1.buildTree(nodes1);
//         tree1.levelOrder(root1);

//         System.out.println("\nSecond Tree:");
//         // Second tree - no need to reset idx!
//         int nodes2[] = {10, 20, -1, -1, 30, -1, -1};
//         BinaryTree tree2 = new BinaryTree();  // New instance, fresh idx
//         Node root2 = tree2.buildTree(nodes2);
//         tree2.levelOrder(root2);

//         System.out.println("\nThird Tree:");
//         // Third tree - still works perfectly!
//         int nodes3[] = {100, 200, 400, -1, -1, 500, -1, -1, 300, -1, 600, -1, -1};
//         BinaryTree tree3 = new BinaryTree();  // New instance, fresh idx
//         Node root3 = tree3.buildTree(nodes3);
//         tree3.levelOrder(root3);
//     }
// }


// The Problem with static Variables
// When you declare a variable as static:
//static int idx = -1;
// This means:

// One copy shared by ALL instances of the class
// Persists throughout the program's lifetime
// Does NOT reset automatically between method calls

// What Happens Step-by-Step
// Without Reset (Your Original Code):
// public static void main(String[] args) {
//     // idx is currently -1 (initial value)
    
//     int nodes[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
//     Node root = tree.buildTree(nodes);  // idx goes from -1 → 12
    
//     // Now idx = 12 (stayed at 12 after building)
    
//     // If you try to build another tree:
//     int nodes2[] = {10, 20, -1, -1, 30, -1, -1};
//     Node root2 = tree.buildTree(nodes2);  // idx starts at 12, not -1!
//     // CRASH! Array index out of bounds
// }
// Visual Example:
// First tree build:
// idx: -1 → 0 → 1 → 2 → 3 → 4 → 5 → 6 → 7 → 8 → 9 → 10 → 11 → 12
//      ↓
//    START  (traverse entire array)
// Second tree build (WITHOUT reset):
// idx: 12 → 13 ❌ (Array has only 7 elements, indices 0-6)
//      ↓
//    WRONG! Should start at -1


// Second tree build (WITH reset):
// BinaryTree.idx = -1;  // Manual reset
// idx: -1 → 0 → 1 → 2 → 3 → 4 → 5 → 6 ✓
//      ↓
//    CORRECT!
// Why It Works the First Time
// Your original code works only once because:

// Java initializes static int idx = -1 when the class loads
// First buildTree() call uses this fresh -1 value
// You never call buildTree() again in the same program

// Real-World Scenarios Where It Breaks

// Multiple trees in same program:

//   Node tree1 = buildTree(array1);  // Works
//    Node tree2 = buildTree(array2);  // FAILS!

// Unit tests:

// java   @Test
//    void test1() { buildTree(array1); }  // Pass
   
//    @Test
//    void test2() { buildTree(array2); }  // FAIL! (idx not reset between tests)

// Web servers (same JVM handles multiple requests)

// The Solution
// Option 1: Manual Reset (Quick Fix)
// BinaryTree.idx = -1;  // Reset before each build
// Node root = tree.buildTree(nodes);
// Option 2: Reset Inside buildTree (Better)
// javapublic static Node buildTree(int nodes[]) {
//     idx = -1;  // Reset at the start
//     return buildTreeHelper(nodes);
// }

// private static Node buildTreeHelper(int nodes[]) {
//     idx++;
//     // ... rest of logic
// }
// Option 3: Remove static (Best)
// javaclass BinaryTree {
//     private int idx = -1;  // Instance variable, not static
    
//     public Node buildTree(int nodes[]) {
//         // Each tree object gets its own idx
//     }
// }
// TL;DR
// static variables remember their value between method calls.
//  Since idx stays at 12 after the first build, you must manually reset it to -1 before building another tree. 
//  Otherwise, it tries to read nodes[13] instead of nodes[0]! 



