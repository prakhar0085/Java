import java.util.*;
public class directedCycle {
    static class Edge{
        int src;
        int dest;

        public Edge(int src , int dest){
            this.src = src;
            this.dest = dest;
        }
    }
    static void createGraph(ArrayList<Edge> graph[]){ // true-- > no cycle
        for(int i = 0 ; i < graph.length ; i++){
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0 , 2));

        graph[1].add(new Edge(1 , 0));

        graph[2].add(new Edge(2 , 3));

        graph[3].add(new Edge(3 , 0));

        
    }

    public static boolean isCycle(ArrayList<Edge>[] graph){
        boolean vis[] = new boolean[graph.length];
        boolean stack[] = new boolean[graph.length];

        for(int i = 0 ; i < graph.length ; i++){
            if(!vis[i]){
                if(isCycleUtil(graph , i , vis ,stack)){
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isCycleUtil(ArrayList<Edge>[] graph , int curr , boolean vis[] , boolean  stack[]){
        vis[curr] = true;
        stack[curr] = true;

        for(int i = 0 ; i < graph[curr].size() ; i++){
            Edge e = graph[curr].get(i);
            if(stack[e.dest]){  // cycle
                return true;
            }
            if(!vis[e.dest] && isCycleUtil(graph, e.dest , vis , stack)){
                return true;
            }
        }
        stack[curr] = false;
        return false;

//  The line stack[curr] = false; is crucial for backtracking in the cycle detection algorithm. 
// Let me explain why it's needed:
// Understanding the stack array
// The stack array tracks the current recursion path - nodes that are currently being explored in the DFS traversal. 
// Think of it as marking nodes that are "in progress."
// Why we need stack[curr] = false;
// When you finish exploring all neighbors of a node and return from the recursive call, you need to remove that 
// node from the current path because:
 
// You're done with this path: The recursion is backtracking, so this node is no longer part of the
//  "current exploration path"
// The node might be visited again via a different path: Just because node X is visited doesn't mean visiting 
// it again is a cycle - it's only a cycle if you reach X while it's still in the current recursion path

//              Graph:
//              0 → 1 → 2
//              ↓
//              3 → 2


//              ## Visual Recursion Stack Representation

// ### Without `stack[curr] = false`:
// ```
// Call Stack               stack[] array
// ───────────              ─────────────
// isCycleUtil(0) ─┐
// isCycleUtil(1) ─┤        [T, T, T, F]
// isCycleUtil(2) ─┘        
//     ↓ return
// isCycleUtil(1)           [T, T, T, F] ⚠️ Still marked!
//     ↓ return
// isCycleUtil(0)           [T, T, T, F] ⚠️ Still marked!
// isCycleUtil(3) ─┐        [T, T, T, T]
//   Check 2: stack[2]=TRUE → FALSE ALARM! ❌
// ```

// ### With `stack[curr] = false`:
// ```
// Call Stack               stack[] array
// ───────────              ─────────────
// isCycleUtil(0) ─┐
// isCycleUtil(1) ─┤        [T, T, T, F]
// isCycleUtil(2) ─┘        
//     ↓ return             [T, T, F, F] ✓ Cleaned!
// isCycleUtil(1)
//     ↓ return             [T, F, F, F] ✓ Cleaned!
// isCycleUtil(0)
// isCycleUtil(3) ─┐        [T, F, F, T]
//   Check 2: stack[2]=FALSE → No cycle ✓
    
}


    public static void main(String[] args) {
        int V = 4;
        ArrayList<Edge> graph[] = new ArrayList[V];
        createGraph(graph);

        System.out.println(isCycle(graph));
    }
    
}
