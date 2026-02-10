import java.util.*;
// public class deque{
//     public static void main(String[] args) {
//         Deque<Integer> d = new LinkedList<>();
//         d.addFirst(1);
//         d.addFirst(2);
//         d.addLast(3);
//         d.addLast(4);
//         System.out.println(d);
//         // d.removeFirst();
//         // System.out.println(d);
//         d.removeLast();
//         System.out.println(d);

//         System.out.println("first element = " + d.getFirst());
//         System.out.println("last element = " + d.getLast());


        
//     }
    
// }



// stack implementation using Deque
// public class deque{

//     static class Stack{
//         Deque<Integer> d = new LinkedList<>();

//         // push
//         public void push(int data){
//             d.addLast(data);
//         }

//         //pop
//         public int pop(){
//             return d.removeLast();
//         }

//         // peek

//         public int peek(){
//             return d.getLast();
//         }
//     }
//     public static void main(String[] args) {
//         Stack s = new Stack();
//         s.push(1);
//         s.push(2);
//         s.push(3);
//         System.out.println("peek = " + s.peek());
//         System.out.println(s.pop());
//         System.out.println(s.pop());
//         System.out.println(s.pop());
        
//     }
// }


// Queue implementation using Deque
public class deque{
    static class Queue{
        Deque<Integer> d = new LinkedList<>();

        //push
        public void add(int data){
            d.addLast(data);
        }

        //remove
        public int remove(){
            return d.removeFirst();
        }

        //peek
        public int peek(){
            return d.getFirst();
        }
    }
    public static void main(String[] args) {
        Queue q = new Queue();
        q.add(1);
        q.add(2);
        q.add(3);

        System.out.println("Peek = " + q.peek());
        System.out.println(q.remove());
        System.out.println(q.remove());
        System.out.println(q.remove());
        
    }
}


