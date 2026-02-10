
// In a linked list, each element (node) can be stored anywhere in memory, and the connection between elements is made using pointers (or references), not position.

// 🔍 In Contrast to Arrays:
// An array stores all its elements next to each other in memory — like boxes lined up side by side.

// A linked list stores its elements scattered in memory, and each node has a reference to the next one.
// Array (Contiguous Memory):
//                     Index:   0      1      2      3
//                    Memory: [10] → [20] → [30] → [40]
//                              ↑      ↑      ↑      ↑
//                           Together in memory (side-by-side)

//  Array memory ----> int[] arr = {10, 20, 30, 40};
//                    Memory Addresses:
//                        1000   1004   1008   1012
//                        [10] → [20] → [30] → [40]
// All elements are side-by-side in memory — their addresses are in sequential order


// Linked List (Non-Contiguous Memory):
//                   Memory: [10 | *]   [30 | *]   [20 | *]   [40 | null]
//                              ↓           ↓         ↓
//                      points to →   points to → points to → End
//                     The nodes are scattered (bikhra huya) across memory but connected by pointers.

// Linkedlist memory----->  Singly Linked List (Non-Contiguous Memory)
//                   Node head = new Node(10);
//                   head.next = new Node(20);
//                   head.next.next = new Node(30);

//                      Address:  3000         5012         9008
//                    Node 1:  [10 | 5012] → [20 | 9008] → [30 | null]
//                               ↑             ↑             ↑
//                  Random memory locations, but each points to the next one
// 10 is stored at address 3000, and it points to node at 5012.
// 20 is stored at 5012, and it points to 9008.
// 30 is the last node, and its pointer is null (end of list).
// 🔁 The link between nodes is maintained using the next pointer, not by position in memory.

public class LinkedList{

  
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


    public void addfirst(int data){

        // step-1 create new node
        Node newNode = new Node(data);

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
            temp = temp.next;    // update
        }
        System.out.println("null");
    }


    public static void main(String[] args) {
        LinkedList ll = new LinkedList();

        ll.print();

        ll.addfirst(2);
        ll.print();

        ll.addfirst(1);
        ll.print();

        ll.addlast(3);
        ll.print();

        ll.addlast(4);
        ll.print();
       
    }
}





// 1. Node Class Static Kyun Hai:
// public static class Node
// Static class ka matlab:

// Ye LinkedList ke andar hai lekin LinkedList object ke bina bhi use kar sakte hain
// Memory mein kam space leta hai
// Faster hai

// Example:
//  Static hai to directly access kar sakte hain:
// LinkedList.Node node = new LinkedList.Node(5);

// // Agar non-static hota to:
// LinkedList list = new LinkedList(); // Pehle object banana padega
// LinkedList.Node node = list.new Node(5); // Phir node banana padega

// 2. Head/Tail Static Kyun Problem Hai:
// public static Node head;
// public static Node tail;
// Static variable ka matlab:

// Sirf ek copy memory mein
// Saare objects same variable use karte hain

// Problem:
// LinkedList list1 = new LinkedList();
// LinkedList list2 = new LinkedList();

// // Dono list1 aur list2 SAME head use kar rahe hain!

// 3. Memory mein kya hota hai:
// Static head/tail ke saath:
// Memory:
// ┌─────────────┐
// │ Static head │ ← Sirf ek copy
// └─────────────┘
//        ↑
//    list1 ← uses this
//    list2 ← uses this (SAME!)


// Non-static head/tail ke saath:
// Memory:
// list1: ┌─────┐
//        │head │ ← Apna alag head
//        └─────┘

// list2: ┌─────┐
//        │head │ ← Apna alag head
//        └─────┘

// 4. Real Example:
// Jaise Bank Account:
// java// GALAT - Static balance
// class BankAccount {
//     static int balance; // Saare accounts ka same balance!
// }

// // SAHI - Non-static balance  
// class BankAccount {
//     int balance; // Har account ka apna balance
// }
// Summary:

// Node class static = Good (memory efficient)
// head/tail static = Bad (sabko same list milta hai)
// head/tail non-static = Good (har object ka apna list)