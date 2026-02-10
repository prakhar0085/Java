

public class stringbuilder {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("");
        for(char ch = 'a' ; ch <= 'z' ; ch++){
            sb.append(ch);
        }

        //Time complexity - O(26)

        System.out.println(sb);
        
    }
    
}

//if we take string in this case the time complexity would be - O(26 * n^2)
        // String str = "Tony";
        // for(char ch = 'a' ; ch<='z' ; ch++){
        //     str += ch;
        // }

        // System.out.println(str);

        // Time complexity -  O(26 * n^2)
        // here n - string lenght
 