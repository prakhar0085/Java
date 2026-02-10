
public class palindrome{

     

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



    //slow fast Approach 
    public Node findMid(Node head){
        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next; // +1
            fast = fast.next.next; // +2
        }
        return slow;   // slow is my midNode
    }


    public boolean checkPalindrome(){

        // base case
        if(head == null || head.next == null){
            return true;
        }
        // step -1  Find mid
        Node midNode = findMid(head);

        // step -2  Reverse 2nd Half
        Node prev = null;
        Node curr = midNode;
        Node next;
        while(curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        Node right = prev; // right half head
        Node left = head;
       // step-3

       while(right != null){
        if(left.data != right.data){
            return false;
        }
        left = left.next;
        right = right.next;
       }

       return true;
 
     
    }
   

    // <-----------------------palindrome checker with the help of array--------------------------->

//     public boolean isPalindrome(Node head) {
//     // Step 1: Count the number of nodes
//     int size = 0;
//     Node temp = head;
//     while (temp != null) {
//         size++;
//         temp = temp.next;
//     }

//     // Step 2: Copy data to array
//     int[] arr = new int[size];
//     temp = head;
//     int index = 0;
//     while (temp != null) {
//         arr[index++] = temp.data;
//         temp = temp.next;
//     }

//     // Step 3: Two-pointer check
//     int start = 0;
//     int end = size - 1;
//     while (start < end) {
//         if (arr[start] != arr[end]) {
//             return false;
//         }
//         start++;
//         end--;
//     }

//     return true;
// }

// <---------------palindrome checker with the help of Arraylist--------------------------->
// public boolean isPalindrome(Node head) {
//     ArrayList<Integer> list = new ArrayList<>();

//     // Step 1: Copy linked list data to array
//     Node temp = head;
//     while (temp != null) {
//         list.add(temp.data);
//         temp = temp.next;
//     }

//     // Step 2: Use two-pointer technique to check palindrome
//     int start = 0;
//     int end = list.size() - 1;

//     while (start < end) {
//         if (!list.get(start).equals(list.get(end))) {
//             return false;
//         }
//         start++;
//         end--;
//     }

//     return true;
// }



    public static void main(String[] args) {
        palindrome ll = new palindrome();
         ll.addfirst(1);
         ll.addfirst(2);
         ll.addlast(2);
         ll.addlast(1);
        
         ll.print(); // 1->2->2->1
         System.out.println(ll.checkPalindrome());
        
       
    }
}
