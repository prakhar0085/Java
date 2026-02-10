
import java.util.Arrays;




public class anagram {

    public static boolean  AnagramChecker(String str1 , String str2){
       str1 = str1.toLowerCase();
       str2 = str2.toLowerCase();

       if(str1.length() == str2.length()){

        char c1[] = str1.toCharArray();
        char c2[] = str2.toCharArray();
        Arrays.sort(c1);
        Arrays.sort(c2);
        boolean result = Arrays.equals(c1, c2);
        if(result){
            return true;
            // System.out.println("String 1 & 2 are anagram");
        }
        else{
            return false;
            // System.out.println("String 1 & 2 are not anagram");
        }
       }
       else{
        System.out.println("String 1 & 2 are not anagram");
    }

    return false;
        

        
        

        
    }
    public static void main(String[] args) {
        String str1 = "race";
        String str2 = "cara";
       System.out.println( AnagramChecker(str1, str2));
       
    }
    
}
