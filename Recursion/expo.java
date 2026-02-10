
//     public static int power(int x , int n){
//         if(n == 0){
//             return 1;
//         }
//         // int xnm1 = power(x , n-1);
//         // int xn = x * xnm1;
//         // return xn;

//         return x * power(x , n - 1);
//     }  
//     public static void main(String[] args) {
//         System.out.println(power(2, 10));
        
//     }
    
// }


// optimized approach
public class expo {
    public static int optmizedPower(int a , int n){
        if(n == 0){
            return 1;
        }

        // int halfPowerSq = optmizedPower(a, n/2) * optmizedPower(a, n/2);  // time complexity is still O(n) as here we are calling optimizes function 2 times
        int halfPower = optmizedPower(a , n/2);
        int halfPowerSq = halfPower * halfPower;  // time complexity is O(logn)



        // n is odd
        if(n % 2 != 0){
            halfPowerSq = a * halfPowerSq;
        }

        return halfPowerSq;

      
    }  
    public static void main(String[] args) {
        int a = 2;
        int n = 10;
        System.out.println(optmizedPower(2, 10));
        
    }
    
}
