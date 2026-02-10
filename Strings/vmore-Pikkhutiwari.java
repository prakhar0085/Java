// how to convert string in integer
public class vmore {
   
    public static void main(String[] args)
    {
        int val;
        String strn1 = "12546";

        val = Integer.parseInt(strn1);
        System.out.println("String value = " + strn1);
        // System.out.println("Integer value = " + val);

    }
}


//occurance of a letter
// using recursion


// public class Main {
//     // Function to count occurrences of a character in a string
//     public static int countInString(char ch, int idx, String s) {
//         // Base case: if the index reaches the end of the string, return 0
//         if (idx == s.length())
//             return 0;
         
//         int count = 0;
 
//         // Check if the current character of the string matches the given character
//         if (s.charAt(idx) == ch)
//             count++;
 
//         // Recursively count occurrences in the remaining part of the string
//         count += countInString(ch, idx + 1, s);
 
//         return count;
//     }
 
//     public static void main(String[] args) {
//         String str = "geeksforgeeks";
//         char c = 'e';
//         System.out.println(countInString(c, 0, str));
//     }
// }

// Normal method
// public class xx {
//     public static int  printOccur(String str){
//         int count = 0;
//         for(int i = 0 ; i < str.length() ; i++){
//             if(str.charAt(i) == 'a'){
//                     count++;
                    
//                 }
                
//              }
//             return count;
//         }
//     public static void main(String[] args) {
//         String str = "aeiouaaa";
        
//         System.out.println(printOccur(str));
//     }
    
// }
