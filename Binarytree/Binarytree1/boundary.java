import java.util.*;

public class boundary {

    static class Node {
        int data;
        Node left;
        Node right;

        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static class BinaryTree {
        static int idx = -1;

        public static Node buildTree(int nodes[]) {
            idx++;
            if (idx >= nodes.length || nodes[idx] == -1) {
                return null;
            }
            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);
            return newNode;
        }

        public static List<Integer> traversal(Node root) {
            List<Integer> res = new ArrayList<>();
            if (root == null) {
                return res;
            }
            if (!isLeaf(root)) {
                res.add(root.data);
            }
            addLeft(root.left, res);
            addLeave(root, res);
            addRight(root.right, res);
            return res;
        }

        public static boolean isLeaf(Node root) {
            return root != null && root.left == null && root.right == null;
        }

        static void addLeft(Node root, List<Integer> res) {
            while (root != null) {
                if (!isLeaf(root)) {
                    res.add(root.data);
                }
                root = root.left != null ? root.left : root.right;
            }
        }

        static void addLeave(Node root, List<Integer> res) {
            if (root == null) {
                return;
            }
            if (isLeaf(root)) {
                res.add(root.data);
            }
            addLeave(root.left, res);
            addLeave(root.right, res);
        }

        static void addRight(Node root, List<Integer> res) {
            Stack<Integer> s = new Stack<>();
            while (root != null) {
                if (!isLeaf(root)) {
                    s.push(root.data);
                }
                root = root.right != null ? root.right : root.left;
            }
            while (!s.isEmpty()) {
                res.add(s.pop());
            }
        }

        static void print(List<Integer> res) {
            for (int val : res) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        // Reset idx before building tree
        BinaryTree.idx = -1;
        
        int nodes[] = {1, 2, 7, 3, 9, 5, 1,0 ,11, 6, 4, 8};
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);
        List<Integer> res = tree.traversal(root);
        tree.print(res);
    }
}


// Without static variable------------------------------------
// import java.util.*;

// public class boundary {

//     static class Node {
//         int data;
//         Node left;
//         Node right;

//         public Node(int data) {
//             this.data = data;
//             this.left = null;
//             this.right = null;
//         }
//     }

//     public static class BinaryTree {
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
//         public List<Integer> traversal(Node root) {
//             List<Integer> res = new ArrayList<>();
//             if (root == null) {
//                 return res;
//             }
//             if (!isLeaf(root)) {
//                 res.add(root.data);
//             }
//             addLeft(root.left, res);
//             addLeave(root, res);
//             addRight(root.right, res);
//             return res;
//         }

//         private boolean isLeaf(Node root) {
//             return root != null && root.left == null && root.right == null;
//         }

//         private void addLeft(Node root, List<Integer> res) {
//             while (root != null) {
//                 if (!isLeaf(root)) {
//                     res.add(root.data);
//                 }
//                 root = root.left != null ? root.left : root.right;
//             }
//         }

//         private void addLeave(Node root, List<Integer> res) {
//             if (root == null) {
//                 return;
//             }
//             if (isLeaf(root)) {
//                 res.add(root.data);
//             }
//             addLeave(root.left, res);
//             addLeave(root.right, res);
//         }

//         private void addRight(Node root, List<Integer> res) {
//             Stack<Integer> s = new Stack<>();
//             while (root != null) {
//                 if (!isLeaf(root)) {
//                     s.push(root.data);
//                 }
//                 root = root.right != null ? root.right : root.left;
//             }
//             while (!s.isEmpty()) {
//                 res.add(s.pop());
//             }
//         }

//         public void print(List<Integer> res) {
//             for (int val : res) {
//                 System.out.print(val + " ");
//             }
//             System.out.println();
//         }
//     }