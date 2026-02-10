

public class addmiddle{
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
        addmiddle ll = new addmiddle();
         ll.addfirst(2);
         ll.addfirst(1);
         ll.addlast(3);
         ll.addlast(4);
         ll.middleadd(2 , 9);
         ll.print();
       
    }
}