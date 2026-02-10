
public class zigzag{

     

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
        for(int i = 0 ; i < size -2 ; i++){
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
            slow = slow .next;
            fast = fast.next;


         }



        // step-3  Remove cycle -> last.next = null
        prev.next = null;
    }



    private Node getMid(Node head){
        Node slow = head;
        Node fast = head.next;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;  // mid node
    }

    private Node merge(Node head1 , Node head2){
        Node mergedLL = new Node(-1);
        Node temp = mergedLL;

        while(head1 != null && head2 != null){
            if(head1.data <= head2.data){
                temp.next = head1;
                head1 = head1.next;
                temp = temp.next;
            }
            else{
                temp.next = head2;
                head2 = head2.next;
                temp = temp.next;
            }
        }

        while(head1 != null){
            temp.next = head1;
            head1 = head1.next;
            temp = temp.next;
        }

        while(head2 != null){
            temp.next = head1;
            head2 = head2.next;
            temp = temp.next;
        }

        return mergedLL.next;
    }




    public Node mergeSort(Node head){

        if(head == null || head.next == null){
            return head;
        }
        // find mid
        Node mid = getMid(head);
        //left & right mergesort
        Node rightHead = mid.next;
        mid.next = null;
        Node newLeft = mergeSort(head);
        Node newRigth = mergeSort(rightHead);

        // merge
        return  merge(newLeft , newRigth);
    }


    public void zigZag(){
        // find mid
        Node slow = head;
        Node fast = head.next;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        Node mid = slow;

        // reverse 2nd half
        Node curr = mid.next;
        mid.next = null;
        Node prev = null;
        Node next;

        while(curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        Node left = head;
        Node right = prev;
        Node nextL , nextR;

        // alt merge - zig-zag
        while(left != null && right != null){
            nextL = left.next;
            left.next = right;
            nextR = right.next;
            right.next = nextL;

            left = nextL;
            right = nextR;

        }
    }





    public static void main(String[] args) {
        zigzag ll = new zigzag();
      ll.addlast(1);
      ll.addlast(2);
      ll.addlast(3);
      ll.addlast(4);
      ll.addlast(5);
      ll.addlast(6);
      // 1->2->3->4->5->6

      ll.print();
      ll.zigZag();
      ll.print();

        
       
    }
}




