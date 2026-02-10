import java.util.Stack;

public class nextgraterelment {
    public static void main(String[] args) {
        int arr[] = {6 , 8 , 0 , 1 , 3};
        
        Stack<Integer> s = new Stack<>();
        int nxtGreater[] = new int[arr.length];

        for(int i = arr.length-1 ; i >= 0 ; i--){   // for(int i = 0 ; i < arr.lenght ; i++)  if we ask nextgreater in the left
            // 1 while
            while(!s.isEmpty() && arr[s.peek()] <= arr[i]){
                s.pop();
            }

            // 2 if-else
        if(s.isEmpty()){
        nxtGreater[i] = -1;
        }
        else{
            nxtGreater[i] = arr[s.peek()];
        }

        // 3 push in stack
        s.push(i);

    }

    for(int i  = 0 ; i < nxtGreater.length ; i++){
        System.out.print(nxtGreater[i] + " ");
    }
    
}
}



// There are so many form of this question 
// 1. nextgreater in Rigth        ---->    for(int i = arr.length-1 ; i >= 0 ; i--)
// 2. nextgreater in left         ---->    for(int i = 0 ; i < arr.lenght ; i++)
// 3. next smaller in Rigth Side  ---->    while(!s.isEmpty() && arr[s.peek()] >= arr[i])
// 4. next smaller in Left Side   ---->    for(int i = 0 ; i < arr.lenght ; i++) or  while(!s.isEmpty() && arr[s.peek()] >= arr[i])