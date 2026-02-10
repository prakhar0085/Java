



//     public static void printhello(){       //public static int printhello();   when we declair return type int 
//         System.out.println("hello world");
//         // return 1;  when return type int 

//     }
//     public static void main(String[] args) {    // MAIN FUNCTION
//         printhello();  // function call




        
//     }
// }


//  Sum of 2 numbers
// public class function{

//     public static void calculatesum(int num1 , int num2) {
       
//         int sum = num1 + num2;
//         System.out.println("Sum is :" + sum);
        
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         calculatesum(a , b);

        
//     }
// }

// import java.util.Scanner;


// public class function{

//     public static int calculatesum(int num1 , int num2) {   // parameters or formal parameters
       
//         int sum = num1 + num2;
//         return sum;
        
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//        int sum= calculatesum(a , b);  //arguments or actual parameters
//         System.out.println("Sum is :" + sum);

        
//     }
// }






// // call by value
// public class function{

//     public static void swap(int a , int b){
//         // swap
//         int temp = a;
//         a = b;
//         b = temp;
//         // System.out.println("a = " + a);
//         // System.out.println("b = " + b);
//     }
//     public static void main(String[] args) {
//         // swap = value exchange
//         int a = 10;
//         int b = 20;
//         swap(a, b);

//         // // swap
//         // int temp = a;
//         // a = b;
//         // b = temp;

//         System.out.println("a = " + a);
//         System.out.println("b = " + b);

        
//     }
// 


//multiply of 2 numbers 
// public class function{

//     public static int multiply(int a , int b){
//         int product = a * b;
//         return product;

//     }
//     public static void main(String[] args) {
//       int product=multiply(10, 29);
//         System.out.println(product);
        
//     }
// }



// factorial of a given number

// public class function{

//     public static int factorial(int n) {
//         int f = 1;
//         for(int i = 1 ; i<=n ; i++){
//             f = f * i;
//         }
//         return f;
        
//     }
//     public static void main(String[] args) {
//         System.out.println(factorial(5));

        
//     }
// }



// binomial coefficient 
// public class function{
    
//     public static int factorial(int n) {
//                 int f = 1;
//                 for(int i = 1 ; i<=n ; i++){
//                     f = f * i;
//                 }
//                 return f;
//             }
    
//     public static int binCoeff(int n , int r) {      // Helper Function
//         int fact_n = factorial(n);
//         int fact_r = factorial(r);
//         int fact_nmr = factorial(n - r);

//         int binCoeff = fact_n / (fact_r * fact_nmr);
//         return binCoeff;

        
//     }
//     public static void main(String[] args) {
//         System.out.println(binCoeff(10, 5));
        
//     }
// }


// function overloading

//public class function{
    
    // using parameter
    // function to calc sum of 2 nums
    // public static int  sum(int a , int b){
    //     return a + b;
    // }
    
    // // function to calc sum of 3 nums
    // public static int  sum(int a , int b , int c){
    //     return a + b + c;
    // }

    // using data type

    // funtion to call int sum
    //public static int  sum(int a , int b){
          //  return a + b;
       // }
        
        // funtion to call float sum
        //public static float  sum(float a , float b){
                 //return a + b;
           // }




   // public static void main(String[] args) {
    //    System.out.println(sum(3 , 5));
      //  System.out.println(sum(3.2f , 4.6f));
        
    // }
// }



