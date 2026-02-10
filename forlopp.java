
// import java.util.Scanner;
// class basic{
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int n  = sc.nextInt();
//        int sum =0;
//        int i = 1;
//        while(i<=n){
//            sum = sum + i;
//            i++;
           

//        }
//        System.out.println("sum is " + sum);
        
       
        
//     }
//    }





// print reverse of a number
// public class forlopp{
//     public static void main(String[] args) {
//         int n = 10899;
//         while(n > 0){
//             int lastdigit = n % 10;
//             System.out.print(lastdigit + " ");
//             n = n / 10;
//         }
//         System.out.println();


        
//     }

// }

// public  class forlopp{
//     public static void main(String[] args) {
//         int n = 10899;
//         int rev = 0;
//         while(n>0){
//             int lastdigit = n % 10;
//             rev = (rev*10) + lastdigit;
//             n = n/10;  // update

//         }
//         System.out.println(rev);
        
//     }
// }


// BREAK statement 
// class forlopp {
//     public static void main(String[] args) {
//         for(int i = 1 ; i <=5; i++){
//             if(i==3){
//                 break;
//             }
//             System.out.println(i);
//         }
//         System.out.println("I am out fo the loop");
//     }
// }


// keep entering till user enters a multiple of 10
// import java.util.*;;
// class forlopp{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//        do { 
//         System.out.print("Enter your number");
//         int n = sc.nextInt();
//         if(n % 10 == 0){
//             break;

//         }
//         System.out.println(n);
           
//        } while (true);
//        System.out.println("your number is mul");

//     }
 
// }


// CONTINUE statement

// class forlopp{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         for(int i = 1 ; i<=5 ; i++){
//             if(i == 3){
//                 continue;
//             }
//             System.out.println(i);
//         }

//     }
// }

// display all no entered by user except multiple of 10

// class forlopp{
//         public static void main(String[] args) {
//             Scanner sc = new Scanner(System.in);
//            do { 
//             System.out.print("Enter your number");
//             int i = sc.nextInt();
//             if(i % 10 == 0){
//                 continue;
    
//             }
//             System.out.println("your number was :" + i);
               
//            } while (true);
           
    
//         }
     
//     }


// check if a no is prime or not

// class forlopp{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
        
//         while (true) { 
//             System.out.println("Enter your number");
//             int n = sc.nextInt();
//             if(n == 2){
//                System.out.println("n is prime number");
        
//         }
//             else{
//                boolean isPrime = true;
//                for(int i = 2 ; i<=n-1 ; i++){  // for(int i = 2 ; i <= math.sqrt(n) ; i++  ) optimize code
//                   if(n % i == 0){
//                     isPrime = false;
//                 }
//             }
//                 if(isPrime == true){
//                    System.out.println("n is prime");
//             }  
//                 else{
//                     System.out.println("n is not prime");
//             }
//         }
        


//     }
            
//         }
        
// }





