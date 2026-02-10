

// import java.util.ArrayList;


// public class basic{
//     public static void main(String[] args) {
//         ArrayList<Integer> list1 = new ArrayList<>();
//         ArrayList<String>  list2 = new ArrayList<>();
//         ArrayList<Boolean> list3  = new ArrayList<>();

//         list1.add(1);     Tc ---> O(1)
//         list1.add(2);
//         list1.add(3);
//         list1.add(4);

        // another add function ===> O(n)
        // list1.add(1 , 9);
        // System.out.println(list1);



       

        // get operation  - O(1)
        // int element = list1.get(2);
        // System.out.println(element);

//         //delete
//         // list1.remove(2);
//         // System.out.println(list1);


//         // set element
//         // list1.set(2, 10);
//         // System.out.println(list1);

//         // contains element
//         // System.out.println(list1.contains(1));
//         // System.out.println(list1.contains(20));

        
        
//     }
// }



// public class basic{
//     public static void main(String[] args) {
//         ArrayList<Integer> list1 = new ArrayList<>();
//         ArrayList<String>  list2 = new ArrayList<>();
//         ArrayList<Boolean> list3  = new ArrayList<>();

//         list1.add(1);
//         list1.add(2);
//         list1.add(3);
//         list1.add(4);
//         list1.add(5);

//         System.out.println(list1.size());

//         // print Arraylist
//         for(int i = 0 ; i < list1.size() ; i++ ){
//             System.out.print(list1.get(i) + " ");
//         }
//         System.out.println();
//      }
// }

//


// print Reverse of an arraylist
// public class basic{
//     public static void main(String[] args) {
//         ArrayList<Integer> list1 = new ArrayList<>();
//         ArrayList<String>  list2 = new ArrayList<>();
//         ArrayList<Boolean> list3  = new ArrayList<>();

//         list1.add(1);
//         list1.add(2);
//         list1.add(3);
//         list1.add(4);
//         list1.add(5);

//       for(int i = list1.size()-1 ; i >= 0 ; i--){
//         System.out.print(list1.get(i) + " ");

//       }
//       System.out.println();
//  }
// }


// Find Maximum in an ArrayList
// public class basic{
//     public static void main(String[] args) {
//         ArrayList<Integer> list1 = new ArrayList<>();
//         list1.add(2);
//         list1.add(5);
//         list1.add(8);
//         list1.add(1);
//         list1.add(9);

//         // int max = list1.get(0);
//         int max = Integer.MIN_VALUE;
//         for(int i = 0 ; i < list1.size() ; i++){
//             // if(max < list1.get(i)){
//             //     max = list1.get(i);
//             // }

//             //          or

//             max = Math.max(max , list1.get(i));
//         }
//         System.out.println("max element = " + max);

      
//     }
// }


// Swap 2 numbers
// public class basic{
//     public static void swap(ArrayList<Integer> list , int idx1 , int idx2){
//         int temp = list.get(idx1);
//         list.set(idx1 , list.get(idx2));
//         list.set(idx2 , temp);

//     }
//     public static void main(String[] args) {
//         ArrayList<Integer> list = new ArrayList<>();
//         list.add(1);
//         list.add(2);
//         list.add(3);
//         list.add(4);
//         list.add(5);

//         int idx1 = 1 , idx2 = 3;
//         System.out.println(list);
//         swap(list, idx1, idx2);
//         System.out.println(list);

       
//     }
// }