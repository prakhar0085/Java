// public class sizeLargest{

//     static class Node{
//         int data;
//         Node left;
//         Node right;

//         public Node(int data){
//             this.data = data;
//             this.left = this.right = null;
//         }
//     }

//     static class Info{
//         boolean isBST;
//         int size;
//         int min;
//         int max;

//         public Info(boolean isBST , int size , int min , int max){
//             this.isBST = isBST;
//             this.size  = size;
//             this.min = min;
//             this.max = max;

//         }
//     }

//     public static int maxBST = 0;

//     public static Info largestBST(Node root){
//         if(root == null){
//             return new Info(true , 0 , Integer.MAX_VALUE , Integer.MIN_VALUE);
//         }

//         Info leftInfo = largestBST(root.left);
//         Info rightInfo = largestBST(root.right);
//         int size = leftInfo.size + rightInfo.size + 1 ;

//         int min = Math.min(root.data , Math.min(leftInfo.min , rightInfo.min));
//         int max = Math.max(root.data , Math.max(leftInfo.max , rightInfo.max));
        
//         if(root.data <= leftInfo.max || root.data >= rightInfo.min){
//             return new Info(false , size , min , max);
//         }

//         if(leftInfo.isBST && rightInfo.isBST){
//             maxBST = Math.max(maxBST , size);
//             new Info(true , size , min , max);
//         }

//         return new Info(false , size , min , max);
//     }



    


//     public static void main(String[] args) {
//        Node root = new Node(50);
//        root.left = new Node(30);
//        root.left.left = new Node(5);
//        root.left.right = new Node(20);

//        root.right = new Node(60);
//        root.right.left = new Node(45);
//        root.right.right = new Node(70);
//        root.right.right.left = new Node(65);
//        root.right.right.right = new Node(80);

//        Info info = largestBST(root);
//        System.out.println("Largest BST size = " + maxBST);

       
        
//     }
// }



//  if we want to modify it to actually print/return the largest BST subtree itself.
public class sizeLargest {

    static class Node {
        int data;
        Node left;
        Node right;

        public Node(int data) {
            this.data = data;
            this.left = this.right = null;
        }
    }

    static class Info {
        boolean isBST;
        int size;
        int min;
        int max;
        Node bstRoot; // Added to track the root of largest BST

        public Info(boolean isBST, int size, int min, int max, Node bstRoot) {
            this.isBST = isBST;
            this.size = size;
            this.min = min;
            this.max = max;
            this.bstRoot = bstRoot;
        }
    }

    public static int maxBSTSize = 0;
    public static Node largestBSTRoot = null;

    public static Info largestBST(Node root) {
        if (root == null) {
            return new Info(true, 0, Integer.MAX_VALUE, Integer.MIN_VALUE, null);
        }

        Info leftInfo = largestBST(root.left);
        Info rightInfo = largestBST(root.right);
        
        int size = leftInfo.size + rightInfo.size + 1;
        int min = Math.min(root.data, Math.min(leftInfo.min, rightInfo.min));
        int max = Math.max(root.data, Math.max(leftInfo.max, rightInfo.max));

        // Check if current subtree is a valid BST
        if (leftInfo.isBST && rightInfo.isBST && 
            (root.left == null || leftInfo.max < root.data) && 
            (root.right == null || rightInfo.min > root.data)) {
            
            // Current subtree is a valid BST
            if (size > maxBSTSize) {
                maxBSTSize = size;
                largestBSTRoot = root;
            }
            return new Info(true, size, min, max, root);
        }

        // Current subtree is not a BST
        return new Info(false, size, min, max, null);
    }

    // Method to print the BST in inorder traversal
    public static void printInorder(Node root) {
        if (root != null) {
            printInorder(root.left);
            System.out.print(root.data + " ");
            printInorder(root.right);
        }
    }

    // Method to print the BST in preorder traversal
    public static void printPreorder(Node root) {
        if (root != null) {
            System.out.print(root.data + " ");
            printPreorder(root.left);
            printPreorder(root.right);
        }
    }

 

    public static void main(String[] args) {
       Node root = new Node(50);
       root.left = new Node(30);
       root.left.left = new Node(5);
       root.left.right = new Node(20);

       root.right = new Node(60);
       root.right.left = new Node(45);
       root.right.right = new Node(70);
       root.right.right.left = new Node(65);
       root.right.right.right = new Node(80);

  

        // Find largest BST
       // Find largest BST
       Info info = largestBST(root);
       
       System.out.println("Largest BST size: " + maxBSTSize);
       
       if (largestBSTRoot != null) {
           System.out.println("Largest BST (preorder): ");
           printPreorder(largestBSTRoot);
           System.out.println();
           
           System.out.println("Largest BST (inorder - should be sorted): ");
           printInorder(largestBSTRoot);
           System.out.println();
       } else {
           System.out.println("No valid BST found!");
       }
   }
}
        
 