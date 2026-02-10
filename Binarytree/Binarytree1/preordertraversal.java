
public class preordertraversal{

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
        // static int idx = -1 is used as a global index counter
        //  that tracks the current position in the preorder traversal array during tree construction
        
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
    }
    public static void main(String[] args) {
        int nodes[] = { 1 , 2, 4, -1 , -1 , 5 , -1 , -1 , 3 , -1 , 6 , -1 , -1};
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);

        tree.preOrder(root);
      

    }
}

// --------------------why index variable static-----------------------
// Why It's Static
// The idx variable is declared as static so that:
// All method calls share the same variable: Since the buildTree method is recursive, all recursive calls need to access and increment the same index counter
// No need to pass as parameter: Without static, you would need to pass the index as a parameter and return it from each recursive call, making the code more complex
// Maintains state across recursive calls: The static variable preserves its value between recursive method invocations
// How It Works in Your Code
// The algorithm reconstructs the binary tree from a preorder array: {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1}
// idx starts at -1 and is immediately incremented to 0 in the first call
// Each recursive call increments idx to move to the next element in the array
// -1 values represent null nodes where the recursion stops and returns null
// The same idx is used across all recursive calls because it's static

// Example Execution Flow
// java
// // Initial: idx = -1, nodes[0] = 1
// buildTree() → idx becomes 0, creates Node(1)
//   buildTree() → idx becomes 1, creates Node(2) (left child)
//     buildTree() → idx becomes 2, creates Node(4) (left child of 2)
//       buildTree() → idx becomes 3, nodes[3] = -1, returns null
//       buildTree() → idx becomes 4, nodes[4] = -1, returns null
//     buildTree() → idx becomes 5, creates Node(5) (right child of 2)
//       // ... and so on


// The Problem with Non-Static
// With non-static idx, each recursive call would get its own separate copy of the variable, causing several critical issues:
// Index resets on every call: Each recursive buildTree() call would start with idx = -1, then increment to 0, always reading the first element of the array
// No shared state: The recursive calls cannot track progress through the array since they don't share the same index counter
// Infinite recursion or incorrect tree: The method would keep trying to build nodes from the same array positions


