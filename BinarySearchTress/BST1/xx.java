import org.w3c.dom.Node;

public class xx {
    


   ArrayList<<Node> list = new ArrayList<>();
    if(root == null){
            return false;
        }

        if(root.data == key){
            return true;
        }

        if(root.data > key){
           Node  root =  search(root.left , key);
           Node IS =  findInorderSuccessor(root.right);
           Node IP =  findInorderSuccessor(root.left);
           
           list.add(IS.data);
           list.add(IP.data);
           return list;



        }else{
            return search(root.right, key);
             Node  root =  search(root.left , key);
           Node IS =  findInorderSuccessor(root.right);
           Node IP =  findInorderSuccessor(root.left);
           ArrayList<<Node> list = new ArrayList<>();
           list.add(IS.data);
           list.add(IP.data);
           return list;
        }

        return list;




    public static Node findInorderSuccessor(Node root){
      while(root.left != null){
            root = root.left;
        }
        return root;
    }

     public static Node findInorderPredecessor(Node root){
      while(root.right  != null){
            root = root.right;
        }
        return root;
    }

}





class CorrectSolution2 {
    
    public ArrayList<Integer> findPreSucc(Node root, int key) {
        ArrayList<Integer> result = new ArrayList<>();
        
        int predecessor = findPredecessor(root, key);
        int successor = findSuccessor(root, key);
        
        result.add(predecessor);
        result.add(successor);
        
        return result;
    }
    
    // Find predecessor (largest value < key)
    private int findPredecessor(Node root, int key) {
        int predecessor = -1;
        
        while (root != null) {
            if(root.data == key){
                predecessor = root.data;
                return predecessor;
            }
            if (root.data < key) {
                predecessor = root.data;  // Potential predecessor
                root = root.right;        // Look for larger predecessor
            } else {
                root = root.left;         // Go left for smaller values
            }
        }
        
        return predecessor;
    }
    
    // Find successor (smallest value > key)
    private int findSuccessor(Node root, int key) {
        int successor = -1;
        
        while (root != null) {
            if(root.data == key){
                successor = root.daat;
                return successor;
            }

            if (root.data > key) {
                successor = root.data;    // Potential successor
                root = root.left;         // Look for smaller successor
            } else {
                root = root.right;        // Go right for larger values
            }
        }
        
        return successor;
    }
}