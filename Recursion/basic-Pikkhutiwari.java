// print no from n to 1(decreasing order)

// class basic{
//     public static void printDec(int n) {

//         // if we remove this if condition then our program will be crashed or we can say that stack overflow 
//         //  whenever we write a recursive funtion in this case we must have a base case and if
//         // we will not have a base then stack overflow condtion will apper
       
//         if(n == 1){
//             System.out.print(n);
//             return;
//         }

//         System.out.print(n + " ");
//         printDec(n-1);
        
//     }
// public static void main(String[] args){
//     int n = 10 ;
//     printDec(n);


// }

// }

// print no from n to 1(increasing order)

// class basic{
//     public static void printInc(int n) {
//         if(n == 1){
//             System.out.print(n +" ");
//             return;
//         }

//        printInc(n-1);
//        System.out.print(n+" ");
       
        
//     }
// public static void main(String[] args){
//     int n = 10 ;
//     printInc(n);
    

// }

// }


// FACTORIAL

// class basic{
//     public static int fact(int n) {

//         if(n == 0 ){
//             return 1;
//         }
//         int fnm1 = fact(n-1);
//         int fn = n * fact(n-1);
//         return fn;
       
       
        
//     }
// public static void main(String[] args){
//     int n = 3 ;
//     System.out.println(fact(n));
    
    

// }

  

// }




// sum of n natural number

class basic{
    public static int calSum(int n) {

        if(n == 1){
            return 1;
        }
        int Snm1 = calSum(n-1);
        int Sn = n + Snm1;
        return Sn;

       
       
        
    }
public static void main(String[] args){
    int n = 3 ;
    System.out.println(calSum(n));
   
    
    

}

  

}



