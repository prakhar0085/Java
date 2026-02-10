import java.util.*;

public class topview {
    static class Node{
        int data;
        Node left , right;
        public Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class Info{
        Node node;
        int hd;

        public Info(Node node , int hd){
            this.node = node;
            this.hd = hd;
        }
    }

    public static void topView(Node root){
        // level order
        Queue<Info> q = new LinkedList<>(); 
        HashMap<Integer , Node> map = new HashMap<>();

        // Even though we store the Node, we extract only the data for printing, 
        // which gives us the flexibility to access the full node when needed but display only the value.
        // So while storing just the data would work for this specific problem, storing the Node object is
        //  a more robust and flexible approach!

    //     HashMap<Integer, Integer> map = new HashMap<>();

    //     if(!map.containsKey(curr.hd)){
    //         map.put(curr.hd, curr.node.data);  // Store just the data
    //    }

        int min = 0 , max = 0;
        q.add(new Info(root, 0));
        q.add(null);

        while(!q.isEmpty()){
            Info curr = q.remove();
            if(curr == null){
                if(q.isEmpty()){
                    break;
                }
                else{
                    q.add(null);
                }
            }
            else{
                if(!map.containsKey(curr.hd)){  // first time my hd is occurring
                    map.put(curr.hd , curr.node);
                }
    
                if(curr.node.left != null){
                    q.add(new Info(curr.node.left, curr.hd - 1));
                    min = Math.min(min , curr.hd - 1);
                }

                if(curr.node.right != null){
                    q.add(new Info(curr.node.right, curr.hd + 1));
                    max = Math.max(max , curr.hd + 1);
                }
            }

            // we can not write like this because if curr value is null by any chance so this line of code will also be excuted 
            // but curr value is null then there will be no horizontal distance for left & right  and this exception is occur
            // Exception in thread "main" java.lang.NullPointerException: Cannot read field "hd" because "curr" is null
            //so we have to put this code into else part

            // if(!map.containsKey(curr.hd)){  // first time my hd is occurring
            //     map.put(curr.hd , curr.node);
            // }

            // if(curr.node.left != null){
            //     q.add(new Info(curr.node.left, curr.hd -1));
            //     min = Math.min(min , curr.hd - 1);
            // }
            // if(curr.node.right != null){
            //     q.add(new Info(curr.node.left.right, curr.hd + 1));
            //     max = Math.max(max , curr.hd + 1);
            // }



        }
        for(int i = min ; i <= max ; i++){
            //  System.out.print(map.get(i)); // we can not write like this 
            // becasue we can not print node if we do this then it will print the address of node 
            System.out.print(map.get(i).data + " ");
           
        }
        System.out.println();
       

    


    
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

             topView(root);

        


    }
    
}
