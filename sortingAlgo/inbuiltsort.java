
import java.util.Arrays;
import java.util.Collections;

// import java.util.*;
// public class inbuiltsort {
//     public static void printArr(int arr[]) {
//         for(int i = 0 ; i<arr.length ; i++){
//             System.out.print(arr[i] + " ");

//         }
//         System.out.println();
//     }
//     public static void main(String[] args) {
//         int arr[] = {5 , 4 , 1 , 3 , 2};
//         //Arrays.sort(arr);
//         Arrays.sort(arr , 0 , 3);
//         printArr(arr);
        
//     }
    
// }
public class inbuiltsort {
    public static void printArr(Integer arr[]) {
        for(int i = 0 ; i<arr.length ; i++){
            System.out.print(arr[i] + " ");

        }
        System.out.println();
    }
    public static void main(String[] args) {
        // int arr[] = {5 , 4 , 1 , 3 , 2}; //Shows error because Collections.reverseOrder() function works in objects and int (primitive variable) so here we need object type variable like (Integer) to solve this problem
        // In Java there are two types of variable 
        // 1. Primitive variable (int)
        // 2. Object variable (Integer)

        Integer arr[] = {5 , 4 , 1 , 3 , 2};  // this array is an object of Integer class because here we use object varibale (integer)
        
        // Arrays.sort(arr , Collections.reverseOrder());
        Arrays.sort(arr , 0 , 3 ,Collections.reverseOrder());
        printArr(arr);
        
    }
    
}
