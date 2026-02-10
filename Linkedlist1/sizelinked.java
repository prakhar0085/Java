public class sizelinked{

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


    public static void main(String[] args) {
        sizelinked ll = new sizelinked();
         ll.addfirst(2);
         ll.addfirst(1);
         ll.addlast(4);
         ll.addlast(5);
         ll.middleadd(2 , 3);
         ll.print(); // 1->2->3->4->5
         System.out.println(ll.size);
       
    }
}



// 1. Static Size Problem:
// public static int size;  // GALAT
// Problem:

// Sirf ek size variable hai saare LinkedList objects ke liye
// Multiple LinkedList objects banayenge to sab same size share karenge
// Confusing aur wrong results milenge

// 2. Real Example:
// javasizelinked list1 = new sizelinked();
// sizelinked list2 = new sizelinked();

// list1.addfirst(10);           // size = 1
// list2.addfirst(20);           // size = 2 (list1 ka bhi!)
// list2.addfirst(30);           // size = 3 (list1 ka bhi!)

// System.out.println(list1.size); // Output: 3 (Galat! Should be 1)
// System.out.println(list2.size); // Output: 3 (Sahi hai)
// 3. Memory Representation:
// Static size:
// ┌─────────────┐
// │ static size │ = 5 (shared by all)
// └─────────────┘
//        ↑
//    list1 ← uses this
//    list2 ← uses this (SAME!)

// Non-static size:
// list1: ┌──────┐
//        │ size │ = 2 (own size)
//        └──────┘

// list2: ┌──────┐
//        │ size │ = 3 (own size)  
//        └──────┘
// 4. Sahi Tarika:
// javapublic class LinkedList {
//     static class Node { ... }
    
//     Node head, tail;     // Non-static
//     int size;            // Non-static
// }
// 5. Why Non-Static Better:

// Independent counting: Har list ka apna size
// Correct results: Sahi number of elements show karega
// Multiple lists: Alag-alag lists bana sakte hain
// Object-oriented: Har object apna state maintain karta hai

// 6. Simple Analogy:
// Static size = Classroom mein ek whiteboard par total students count
// - Sab classes same number dekhenge (galat!)

// Non-static size = Har class ka apna register
// - Har class apne students count kar sakti hai (sahi!)
// Summary:

// head, tail, size - sab non-static hone chahiye
// Node class - static rakh sakte hain (memory efficient)
// Each LinkedList object should have its own independent state

// Tumhare code mein sirf static hatao head, tail, aur size se!