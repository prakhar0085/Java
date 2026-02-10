
import java.util.Stack;


public class stockspanproblem {

    public static void stockSpan(int stocks[] , int span[]){
        Stack<Integer> s = new Stack<>();
        span[0] = 1;
        s.push(0);

        for(int i = 1 ; i< stocks.length ; i++){
            int currPrice = stocks[i];
            while(!s.isEmpty() && currPrice >= stocks[s.peek()]){
                s.pop();
            }
            if(s.isEmpty()){
                span[i] = i+1;
            }
            else{
                int prevHigh = s.peek();
                span[i] = i - prevHigh;
            }

            s.push(i);
        }
    }
    public static void main(String[] args) {
        int stocks[] = {100 , 80 , 60 , 70 , 60 , 85 , 100};
        int span[] = new int[stocks.length];
        stockSpan(stocks , span);

        for(int i = 0 ; i < span.length ; i++){
            System.out.println(span[i] + " ");
        }
        
    }
    
}




// --------------------Stateful Object (StockSpanner):-------------------------
// java// Data comes one by one (streaming)
// StockSpanner spanner = new StockSpanner();
// int span1 = spanner.next(100);  // Day 1
// int span2 = spanner.next(80);   // Day 2  
// int span3 = spanner.next(60);   // Day 3
// // ... continues as data arrives
// Characteristics:

// State: Maintains history in instance variables
// Memory: Persists data between calls
// Usage: Real-time, streaming data
// Object lifetime: Lives throughout multiple operations

// ---------------------Stateless Static Method (Batch Processing):---------------------
// java// All data available upfront
// int[] stocks = {100, 80, 60, 70, 60, 75, 85};
// int[] spans = new int[stocks.length];
// StockSpanProblem.stockSpan(stocks, spans);
// // Result: spans = [1, 1, 1, 2, 1, 4, 6]
// Characteristics:

// No state: No instance variables, no memory between calls
// Memory: Local variables created and destroyed within method
// Usage: All data known beforehand
// Object lifetime: No object needed, just call static method

// Real-World Analogies:
// ----------------------------Streaming (StockSpanner):---------------------------------
// 📺 Live TV News
// - Stock prices announced one by one
// - Each announcement needs context of previous prices
// - System must "remember" previous prices
//------------------------------ Batch Processing:----------------------------------------
// 📊 End-of-day Report
// - All stock prices for the day collected
// - Process entire day's data in one analysis
// - No need to remember anything after processing


// Memory Usage:
// Stateful Object:
// javaStockSpanner spanner = new StockSpanner();
// // Memory: stack + prices list (grows over time)
// spanner.next(100); // Memory: [100]
// spanner.next(80);  // Memory: [100, 80]  
// spanner.next(60);  // Memory: [100, 80, 60]
// // Memory keeps growing...


// Batch Processing:
// javastockSpan(stocks, spans);
// // Memory: only local stack variable
// // After method ends: all memory freed
// // No persistent state

// When to Use Each:
// ScenarioApproachReal-time trading systemStockSpanner (streaming)Historical data analysisBatch processingLive stock tickerStockSpanner (streaming)End-of-day calculationsBatch processingData comes over timeStockSpanner (streaming)All data available at onceBatch processing
// The key difference is when and how the data arrives - piece by piece vs. all at once!
