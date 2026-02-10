
public class detectcycle{

     

    public static class Node{
        int data;
        Node next;

        public Node(int data){   // constructor
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;


    public void addfirst(int data){

        // step-1 create new node
        Node newNode = new Node(data);
        size++;

        if(head == null){
            head = tail = newNode;
            return;
        }
        

        // step-2 newNode next = head
        newNode.next = head;

        // step-3
        head = newNode;


    }


    
    public void addlast(int data){

        // step-1 create new node
        Node newNode = new Node(data);
        size++;

        if(head == null){
            head = tail = newNode;
            return;
        }
        

        // step-2 newNode next = head
        tail.next = newNode;

        // step-3
        tail = newNode;


    }

    public void print(){
        // if our linkedlist is empty
        if(head == null){
            System.out.println("LL is empty");
            return;
        }



        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public void middleadd(int idx , int data){
        if(idx == 0){
            addfirst(data);
            return;
        }

        Node newNode = new Node(data);
        size++;
        Node temp = head;
        int i = 0;
        
        while(i < idx-1){
            temp = temp.next;
            i++;
        }
        //i = idx-1; temp -> prev
        newNode.next = temp.next;
        temp.next = newNode;
    }


    public int removeFirst(){

        if(size == 0){
            System.out.println("LL is empty");
            return Integer.MIN_VALUE;
        }
        else if(size == 1){
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;

        }

        int val = head.data;
        head = head.next;
        size--;
        return val;
    }


    public int removelast(){

        if(size == 0){
            System.out.println("LL is empty");
            return Integer.MIN_VALUE;
        }
        else if(size == 1){
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;

        }

        // prev : i = size-2
        Node prev = head;
        for(int i = 0 ; i < size - 2 ; i++){
            prev = prev.next;

        }

        int val = prev.next.data;  // tail data (deleted data)  
        prev.next = null;
        tail = prev;
        size--;
        return val;
    }




    // Search key
    public int itrSearch(int key) {
        Node temp = head;
        int i = 0;

        while(temp != null){
            if(temp.data == key){  // key found
                return  i;
            }
            temp = temp.next;
            i++;
        }

        //key not found 
        return -1;
        
    }


    public int helper(Node head , int key){    // time complexity - O(n)
        if(head == null){
            return -1;
        }
        if(head.data == key){
            return 0;
        }

        int idx = helper(head.next, key);
        if(idx == -1){
            return -1;
        }

        return idx+1;
    }

    public int recSearch(int key){
        return helper(head, key);
    }



    public void reverse(){
        Node prev = null;
        Node curr = tail = head;
        Node next;

        while(curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        head = prev;
    }


    public void deleteNthfromEnd(int n){
        // calculate size
        int sz = 0;
        Node temp = head;
        while(temp != null){
            temp = temp.next;
            sz++;
        }


        if(n == sz){
            head = head.next; // remove first
            return;
        }

        // sz-1
        int i = 1;
        int iToFind = sz-n;
        Node prev = head;
        while(i < iToFind){
            prev = prev.next;
            i++;
        }

        prev.next = prev.next.next;
        return;

    }


    public static boolean isCycle(){
        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;  //+1
            fast = fast.next.next;   // +2
            if(slow == fast){
                return true;  // cycle exist
            }
        }
        return false;    // cycle  does not exist
    }

    // detect cycle with the help of HashSet
    //    public ListNode detectCycle(ListNode head) {
    //     Set<ListNode> visited = new HashSet<>();
    //     ListNode current = head;
        
    //     while (current != null) {
    //         // If node already visited, it's the cycle start
    //         if (visited.contains(current)) {
    //             return current;
    //         }
            
    //         // Mark this node as visited
    //         visited.add(current);
    //         current = current.next;
    //     }
        
    //     // No cycle found
    //     return null;
    // }


    // if we have to return index 
//     public int detectCycleIndex(ListNode head) {
//         Set<ListNode> visited = new HashSet<>();
//         ListNode current = head;
//         int index = 0;
        
//         while (current != null) {
//             if (visited.contains(current)) {
//                 return index;
//             }
            
//             visited.add(current);
//             current = current.next;
//             index++;
//         }
        
//         return -1;
//     }
// }


    // remove cycle

    public static void removeCycle(){
        // step-1  detect cycle
        Node slow = head;
        Node fast = head;

        boolean cycle = false;

        while(fast != null && fast.next != null){
            slow = slow.next;  //+1
            fast = fast.next.next;   // +2
            if(slow == fast){
                cycle = true;
                break;
            }
        }

        if(cycle == false){
            return;
        }


        // step-2 find meeting point
         slow = head;
         Node prev = null;    // last node
         while(slow != fast){
            prev = fast;
            slow = slow.next;
            fast = fast.next;


         }



        // step-3  Remove cycle -> last.next = null
        prev.next = null; 
    }





    public static void main(String[] args) {
       head = new Node(1);
       Node temp = new Node(2);
       head.next = temp;
       head.next.next = new Node(3);
       head.next.next.next = temp;
       
       
       // 1->2->3->2    cycle exist

       System.out.println(isCycle());

       removeCycle();
       System.out.println(isCycle());

        
       
    }
}


