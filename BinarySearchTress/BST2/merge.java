import java.util.*;
public class merge{

    static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data = data;
            this.left = this.right = null;
        }
    }

  

    public static Node createBST(ArrayList<Integer> inorder , int st , int end){
        if(st > end){
            return null;
        }
        int mid = (st + end) /2;
        Node root = new Node(inorder.get(mid));
        root.left = createBST(inorder, st, mid-1);
        root.right = createBST(inorder, mid + 1, end);

        return root;
    }

    public static void getInorder(Node root , ArrayList<Integer> inorder){
        if(root == null){
            return;
        }
        getInorder(root.left, inorder);
        inorder.add(root.data);
        getInorder(root.right, inorder);
    }

    

    public static Node mergeBST(Node root1 , Node root2){
        //step-1
        ArrayList<Integer> arr1 = new ArrayList<>();
        getInorder(root1, arr1);

        // step -2
        ArrayList<Integer> arr2 = new ArrayList<>();
        getInorder(root1, arr2);

        // merge
        int i = 0 , j = 0;
        ArrayList<Integer> finalArr = new ArrayList<>();
        while(i < arr1.size() && j < arr2.size()){
            if(arr1.get(i) <= arr2.get(j)){
                finalArr.add(arr1.get(i));
                i++;
            }else{
                finalArr.add(arr2.get(i));
                j++;
            }
        }

        while(i < arr1.size()){
            finalArr.add(arr1.get(i));
               i++;
        }

        while(i < arr2.size()){
            finalArr.add(arr2.get(i));
               j++;
        }

        //sorted AL -> Balanced BST
       return  createBST(finalArr, 0, finalArr.size()-1);


    }

    public static void preOrder(Node root){
        if(root == null){
            return;
        }
        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }


    public static void main(String[] args) {
    // BST - 1
      Node root1 = new Node(2);
      root1.left = new Node(1);
      root1.right = new Node(4);


    // BST - 2
      Node root2 = new Node(9);
      root2.left = new Node(3);
      root2.right = new Node(12);

      Node root = mergeBST(root1, root2);
    }
}
