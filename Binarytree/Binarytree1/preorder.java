public class preorder{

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
    }
    public static void main(String[] args) {
        int nodes[] = { 1 , 2, 4, -1 , -1 , 5 , -1 , -1 , 3 , -1 , 6 , -1 , -1};
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);
        System.out.println(root.data);

    }
}


// System.out.println(root);
// When you write System.out.println(root), it prints the memory address (or hash code) because 
// you're printing the object reference itself, not the data inside it.
// Here's what happens:

// root is a reference to a Node object
// When you pass an object to System.out.println(), it calls the object's toString() method
// Since your Node class doesn't override the toString() method, it uses the default one from Object class
// The default toString() method returns a string in the format: ClassName@HashCode

// That's why you see something like: preorder$Node@15db9742


// Why idx needs to be static:
// The idx variable must be shared across all recursive calls of the buildTree method. Here's why:

// Tracking position in the array: As you recursively build the tree, you need to keep track of which 
// element in the nodes[] array you're currently processing. Each recursive call needs to access and 
// increment the same idx variable.
// Without static: If idx were not static (instance variable), each recursive call would work with a separate copy 
// or wouldn't maintain the state properly across the recursive calls. The index would reset or not increment 
// correctly.
// With static: Being static means there's only ONE idx variable shared by all calls to buildTree, so when you 
// increment it in one recursive call, that change is visible to all other calls

//...................................................................................................................
// While using static works here, it has a drawback: the idx remains at its last value even after the method 
// completes. If you call buildTree again without resetting idx = -1, it will fail.

// Method 1: Manual Reset Before Each Call
// Reset idx to -1 before calling buildTree:

// public static void main(String[] args) {
//     int nodes[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
//     BinaryTree tree = new BinaryTree();
    
//     // First tree
//     BinaryTree.idx = -1;  // Reset before building
//     Node root1 = tree.buildTree(nodes);
  
//     // Second tree
//     int nodes2[] = {10, 20, -1, -1, 30, -1, -1};
//     BinaryTree.idx = -1;  // Reset again
//     Node root2 = tree.buildTree(nodes2);
// }





// Method 3: Use Instance Variable + Constructor Reset
// Make idx an instance variable and reset in constructor:
// static class BinaryTree{
//     int idx;  // Not static anymore
    
//     BinaryTree(){
//         this.idx = -1;  // Reset on each new instance
//     }
    
//     public Node buildTree(int nodes[]){  // Not static anymore
//         idx++;
//         if(nodes[idx] == -1){
//             return null;
//         }
//         Node newNode = new Node(nodes[idx]);
//         newNode.left = buildTree(nodes);
//         newNode.right = buildTree(nodes);
//         return newNode;
//     }
// }

// // Usage:
// BinaryTree tree1 = new BinaryTree();  // idx = -1
// Node root1 = tree1.buildTree(nodes1);

// BinaryTree tree2 = new BinaryTree();  // idx = -1 again
// Node root2 = tree2.buildTree(nodes2);