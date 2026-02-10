


//     public static void printLetters(String str){
//         for(int i =0 ; i<str.length() ; i++){
//             System.out.print(str.charAt(i) + " ");
//         }
//         System.out.println();
//     }
//     public static void main(String[] args) {
//         // Scanner sc = new Scanner(System.in);
//         // String name;
//         // // name = sc.next(); //next() takes only one word
//         // name = sc.nextLine();
//         // System.out.println(name);



//         // String fullName = "Tony Star";
//         // System.out.println(fullName.length());



//         // String concatenation
//         String firstName = "Prakhar";
//         String lastName = "Tiwari";
//         String fullName = firstName + " " + lastName;
//         System.out.println(fullName + "");

//         // System.out.println(fullName.charAt(1));

//         printLetters(fullName);
        
//     }
// }


//Palindrome problem
class basic{

    public static boolean isPalindrome(String str){
        for(int i = 0 ; i<str.length()/2 ; i++){
            int n = str.length();
            if(str.charAt(i) != str.charAt(n-1-i)){
                //not a palindrome
                return false;

            }
        }
        return true;

    }
    public static void main(String[] args) {
        String str = "racecar";
        System.out.println(isPalindrome(str));
        
        
    }
}