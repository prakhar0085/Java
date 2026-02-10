
public class  postordertraversal{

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
        public static Node buildTree(int nodes[]){
            idx++;
            if(nodes[idx] == -1){
                return null;
            }

            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);

            return newNode;

        }

        public static void preOrder(Node root){
            if(root == null){
                // System.out.print("-1"+ " ");
                return;
            }
            System.out.print(root.data + " ");
            preOrder(root.left);
            preOrder(root.right);

        }
        
        
            public static void InOrder(Node root){
                if(root == null){
                    return;
                }
                InOrder(root.left);
                System.out.println(root.data + " ");
                InOrder(root.right);
        
            }

            
            public static void postOrder(Node root){
                if(root == null){
                    return;
                }

                postOrder(root.left);
                postOrder(root.right);
                System.out.print(root.data + " ");
                
        
            }
        }
            public static void main(String[] args) {
                int nodes[] = { 1 , 2, 4, -1 , -1 , 5 , -1 , -1 , 3 , -1 , 6 , -1 , -1};
                BinaryTree tree = new BinaryTree();
                Node root = tree.buildTree(nodes);
         
               tree.postOrder(root);

    }
}



// Excellent observation! You've spotted something important about Java's static nested classes. Let me clarify:
// Understanding static class BinaryTree
// When you declare a nested class as static (like static class BinaryTree), it means:
// It's a static nested class, NOT that the class itself behaves like a static variable
// You can still create instances of it - the static keyword here has a different meaning than when used with variables or methods

// What static means for nested classes:
// static class BinaryTree {
//     // This is a STATIC NESTED CLASS
// }
// Static nested class means:

// ✅ Can be instantiated without an instance of the outer class
// ✅ Does NOT have access to instance members of the outer class
// ✅ Can be accessed as OuterClass.NestedClass

// vs
// Non-static nested class (Inner class):
// class BinaryTree {
//     // This is an INNER CLASS (non-static)
// }

// ❌ CANNOT be instantiated without an instance of the outer class
// ✅ HAS access to instance members of the outer class
// Must be created as: outerInstance.new BinaryTree()

// Example to show the difference:
// public class Example {
//     int outerVar = 10;
    
//     // Static nested class
//     static class StaticNested {
//         void display() {
//             // System.out.println(outerVar);  // ❌ ERROR! Can't access
//         }
//     }
    
//     // Non-static inner class
//     class InnerClass {
//         void display() {
//             System.out.println(outerVar);  // ✅ Can access!
//         }
//     }
    
//     public static void main(String[] args) {
//         // Static nested class - direct instantiation
//         StaticNested obj1 = new StaticNested();  // ✅ Works!
        
//         // Inner class - needs outer instance
//         Example outer = new Example();
//         InnerClass obj2 = outer.new InnerClass();  // ✅ Works!
        
//         // This would be an error:
//         // InnerClass obj3 = new InnerClass();  // ❌ ERROR!
//     }
// }
// In your code:
// javapublic class levelordertraversal {
//     static class BinaryTree {  // Static nested class
//         // ...
//     }
    
//     public static void main(String[] args) {
//         // Creating instance is perfectly fine!
//         BinaryTree tree1 = new BinaryTree();  // ✅ Correct!
//         BinaryTree tree2 = new BinaryTree();  // ✅ Also correct!
//     }
// }
// Key Takeaway:

// static class = Can create instances easily, but it's independent from the outer class
// The word "static" for nested classes means "independent", not "single instance" or "class-level only"
// You still create instances using new BinaryTree() - each instance has its own idx variable
// If BinaryTree wasn't static, you'd need: levelordertraversal outer = new levelordertraversal(); BinaryTree tree = outer.new BinaryTree(); (awkward!)

// That's why it's common to make nested classes static when they don't need access to the outer class's instance variables - it makes them easier to use!
