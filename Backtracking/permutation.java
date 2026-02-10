public class permutation {
    public static void findPermutation(String str , String ans){
        // base case
        if(str.length() == 0){
            System.out.println(ans);
            return;
        }

        // recursion
        for(int i = 0 ; i < str.length() ; i++){
            char curr = str.charAt(i);
            // how to delete char in a string?
            // "abcde" => "ab" + "de" = "abde"
            // str = str.substring(0 , i) + str.substring(i+1);  because we chnage here so our loop will not work
            String Newstr = str.substring(0 , i) + str.substring(i+1);
            findPermutation(Newstr, ans + curr);
        }
    }
    public static void main(String[] args) {
        String str = "abc";
        findPermutation(str, "");


        
            
           
        
        
    }
    
}
