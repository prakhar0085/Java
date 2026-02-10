public class diameter{
    public class heigth {
        static class Node{
            int data;
            Node left , right;
            public Node(int data){
                this.data = data;
                this.left = null;
                this.right = null;
            }
        }
        
        public static int Height(Node root){
            if(root == null){  
                return 0;
            }
            int lh = Height(root.left);
            int rh = Height(root.right);
            return Math.max(lh , rh) + 1;
        }


        // Approach ---> 1 ---> TC -> O(N*N)
        // public static int Diameter(Node root){
        //     if(root == null){
        //         return 0;
        //     }

        //     int leftDiam = Diameter(root.left);
        //     int leftHt = Height(root.left);
        //     int rightDiam = Diameter(root.right);
        //     int rightHt = Height(root.right);

        //     int selfDiam = leftHt + rightHt + 1;
        //     return Math.max(selfDiam , Math.max(leftDiam , rightDiam));


        // }


        // Approach ---> 2 --> TC -> O(N)

        static class Info{
            int diam;
            int ht;

            public Info(int diam , int ht){
                this.diam = diam;
                this.ht = ht;
            }
        }

        public static Info Diameter2(Node root){
            if(root == null){
                return new Info(0 , 0);
            }

            Info leftInfo = Diameter2(root.left);
            Info rightInfo = Diameter2(root.right);

            int diam = Math.max(Math.max(leftInfo.diam , rightInfo.diam) , leftInfo.ht + rightInfo.ht + 1);
            int ht = Math.max(leftInfo.ht , rightInfo.ht) + 1;
            return new Info(diam , ht);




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
            
            //  System.out.println(Diameter2(root)); // return info object and we need diameter so Diameter2(root).diam
    
             System.out.println(Diameter2(root).diam);
             System.out.println(Diameter2(root).ht);
        }
        
    }
    
}    



// Given the root of a binary tree, return the length of the diameter of the tree.
// The diameter of a binary tree is the length of the longest path between any two nodes in a tree. 
// This path may or may not pass through the root.
// The length of a path between two nodes is represented by the number of edges between them.

// but if we consider edges instead of nodes then it gives different diameter why

// You're absolutely right to question this! Let me clarify the confusion about edges vs nodes and show you why the standard definition uses edges.


// Binary Tree Diameter: Edges vs Nodes Explanation
// Interactive artifact 
// You're asking a great question! The reason we get different diameters is because there are actually two valid ways to define diameter:

// Standard Definition (Edges): Count the number of edges in the longest path
// Alternative Definition (Nodes): Count the number of nodes in the longest path
// Your original code with + 1 was calculating the node-based diameter, which is mathematically correct but not the standard definition used in most coding problems.

// Why does this matter?

// LeetCode and most platforms use the edge-based definition
// Graph theory typically uses edge-based distances
// Algorithm textbooks usually follow the edge-based convention
// The key difference:

// If the longest path has 4 nodes, it has 3 edges
// Edge-based diameter = 3
// Node-based diameter = 4
// Both are correct interpretations, but you need to know which one the problem is asking for. In competitive programming and technical interviews, the edge-based definition is overwhelmingly more common.

// So your instinct to question this was spot-on! The + 1 version isn't wrong - it's just solving a slightly different problem. Always read the problem statement carefully to see which definition they want.

// class Solution {
//     public int diameterOfBinaryTree(TreeNode root) {
//         if(root == null){
//             return 0;
//         }
//         int lD = diameterOfBinaryTree(root.left);
//         int rD = diameterOfBinaryTree(root.right);

//         int lh = height(root.left);
//         int rh = height(root.right);

//         int selfdiam = lh + rh ;
//         return Math.max(Math.max(lD , rD) , selfdiam);
        
//     }
//     private int height(TreeNode root){
//         if(root == null){
//             return 0;
//         }
//         int lh = height(root.left);
//         int rh = height(root.right);
//         int height = Math.max(lh , rh) + 1;
//         return height;
//     }
// }