import java.util.LinkedList;

public class frameworkLL {
    public static void main(String[] args) {
        // create
        LinkedList<Integer> ll = new LinkedList<>();

        // add
        ll.addLast(1);
        ll.addLast(2);
        ll.addFirst(0);
        //0->1->2
        System.out.println(ll);


        // remove
        ll.removeLast();
        ll.removeFirst();
        System.out.println(ll);
        
    }
    
}

// Palindrome checker with the help of <-----JAVA COLLECTION FRAME WORK--------->
// import java.util.LinkedList;

// public class LinkedListPalindromeCF {

//     // Function to check if the LinkedList is a palindrome
//     public static boolean isPalindrome(LinkedList<Integer> list) {
//         int left = 0;
//         int right = list.size() - 1;

//         while (left < right) {
//             if (!list.get(left).equals(list.get(right))) {
//                 return false;
//             }
//             left++;
//             right--;
//         }

//         return true;
//     }

//     public static void main(String[] args) {
//         LinkedList<Integer> ll = new LinkedList<>();
//         ll.add(1);
//         ll.add(2);
//         ll.add(2);
//         ll.add(1);

//         System.out.println("Is palindrome? " + isPalindrome(ll));
//     }
// }

// <----------------- Time and Space Complexity---------------------->
// TC----> O(n^2)
// Using .get(index) on a LinkedList is O(n), so this code is O(n²) in the worst case. 
// For better performance, you'd typically copy elements to an ArrayList or array first.

// SC ----> O(1)

