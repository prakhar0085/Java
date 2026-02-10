// check if a no is odd or even

// public class ques {
//     public static void oddOrEven(int n){
//         int bitMask = 1;
//         if((n & bitMask) == 0){
//             //even'
//             System.out.println("even no");
//         }else{
//             System.out.println("odd no");
//         }
//     }
//     public static void main(String[] args) {
//         oddOrEven(3);
//         oddOrEven(2);
//         oddOrEven(14);
        
//     }
    
// }

// operations

// get Ith bit
// public class ques {
//     public static int getIthBit(int n , int i){
//         int bitMask = 1<<i;
//         if((n & bitMask) == 0){
//            return 0;
//         }else{
//            return 1;
//         }
//     }
//     public static void main(String[] args) {
//        System.out.println(getIthBit(10, 2));
//     }
    
// }


// set Ith bit
// public class ques {
//     public static int setIthBit(int n , int i){
//         int bitMask = 1<<i;
//        return n | bitMask;
//     }
//     public static void main(String[] args) {
//        System.out.println(setIthBit(10, 2));
//     }
    
// }



// clear Ith bit
// public class ques {
//     public static int clearIthBit(int n , int i){
//         int bitMask = ~(1<<i);
//        return n & bitMask;
//     }
//     public static void main(String[] args) {
//        System.out.println(clearIthBit(10, 1));
//     }
    
// }

//Update Ith bit
public class ques {

    public static int clearIthBit(int n , int i){
                int bitMask = ~(1<<i);
               return n & bitMask;
            }
    public static int updateIthBit(int n , int i , int newBit){
       
        //simple method
        // if(newBit == 0){
        //     return clearIthBit(n , i);
        // }else{
        //     return setIthBit(n , i);
        // }

        // Method -2
        n = clearIthBit(n , i);
        int BitMask = newBit<<i;
        return n | BitMask;
   
       
    }
    public static void main(String[] args) {
       System.out.println(updateIthBit(10, 2 , 1));
    }
    
}

