

public class kthancestor{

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


    public static int kthAncestor(Node root , int n , int k){
        if(root == null){
            return -1;
        }
        if(root.data == n){
            return 0;
        }

        int leftDist = kthAncestor(root.left, n, k);
        int rightDist = kthAncestor(root.right, n, k);

        if(leftDist == -1 && rightDist == -1){
            return -1;
        }

        int max = Math.max(leftDist , rightDist);
        if(max + 1 == k){
            System.out.println(root.data);
            return -1; 
        }
        return max + 1;
    }

    public static void main(String[] args) {

         /*
            
                  1
                /   \
               2     3
              / \   / \
             4   5 6   7
    
             */
            
        Node root = new Node(1);
        root.left = new Node(2); 
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        int n = 6 , k = 1;
       kthAncestor(root, n, k);

        
       

    }
}


// Great question! Let me explain the logic of how the algorithm knows to check upward.
// Key Insight: The Recursion Naturally Goes Upward
// The crucial thing to understand is the order of execution:

// First, we go DOWN (through recursive calls) until we find the target node n
// Then, we come back UP (through return statements) to the ancestors

// When max + 1 == k is checked, we're already coming back up from the recursion. Let me trace through an example:
// Example Trace
// Tree:
//         1
//        / \
//       2   3
//      / \
//     4   5

// Find: 3rd ancestor of node 4
// Execution Flow:
// javakthAncestor(1, 4, 3)  // Start at root
//   |
//   ├─> kthAncestor(2, 4, 3)  // Go left
//   |     |
//   |     ├─> kthAncestor(4, 4, 3)  // Go left, FOUND node 4!
//   |     |     returns 0  ← Distance from 4 to 4 is 0
//   |     |
//   |     ├─> Back at node 2
//   |     |    leftDist = 0, rightDist = -1
//   |     |    max = 0
//   |     |    Check: 0 + 1 == 3? No
//   |     |    returns 1  ← Distance from 2 to 4 is 1
//   |     |
//   ├─> Back at node 1
//   |    leftDist = 1, rightDist = -1
//   |    max = 1
//   |    Check: 1 + 1 == 3? No
//   |    returns 2  ← Distance from 1 to 4 is 2
// ```

// ## Why It Checks "Upward"

// The algorithm **doesn't need to decide** whether to check upward or downward because:

// - **The recursion stack automatically ensures we only go upward** after finding the node
// - Once we find node `n` (return 0), every subsequent return is to a parent/ancestor
// - The distance increases by 1 at each level as we return up the call stack

// ## Visual Representation
// ```
// Current node is at distance (max + 1) from target
//           ↓
//         [1]  ← max=1, max+1=2 (2nd ancestor)
//          |
//         [2]  ← max=0, max+1=1 (1st ancestor)
//          |
//         [4]  ← returns 0 (found the target)
// The return values naturally propagate upward through parent nodes only, so max + 1 always represents the distance from the current node to the target node, measured as we traverse back up to the root.

