
import java.util.*;

public class BFS {

    static class Edge {

        int src;
        int dest;
        int wt;

        public Edge(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }

    static void createGraph(ArrayList<Edge> graph[]) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }
        graph[0].add(new Edge(0, 1, 1));
        graph[0].add(new Edge(0, 2, 1));

        graph[1].add(new Edge(1, 0, 1));
        graph[1].add(new Edge(1, 3, 1));

        graph[2].add(new Edge(2, 0, 1));
        graph[2].add(new Edge(2, 4, 1));

        graph[3].add(new Edge(3, 1, 1));
        graph[3].add(new Edge(3, 4, 1));
        graph[3].add(new Edge(3, 5, 1));

        graph[4].add(new Edge(4, 2, 1));
        graph[4].add(new Edge(4, 3, 1));
        graph[4].add(new Edge(4, 5, 1));

        graph[5].add(new Edge(5, 3, 1));
        graph[5].add(new Edge(5, 4, 1));
        graph[5].add(new Edge(5, 6, 1));

        graph[6].add(new Edge(6, 5, 1));
    }

    public static void bfs(ArrayList<Edge> [] graph){
        Queue<Integer> q = new LinkedList<>();
        boolean vis[] = new boolean[graph.length];
        q.add(0); // source = 0

        while(!q.isEmpty()){
            int curr = q.remove();

            if(!vis[curr]){
                System.out.print(curr + " ");
                vis[curr] = true;
                for(int i = 0 ; i < graph[curr].size();i++){
                    Edge e = graph[curr].get(i);
                    q.add(e.dest);
                }
            }
        }
    }

    public static void main(String[] args) {
        int V = 7;    // 
       ArrayList<Edge>[] graph = new ArrayList[V]; 
        createGraph(graph);
        bfs(graph);

    }

}



// The efficiency of BFS vs DFS depends on what you're trying to do and the structure of your graph. Neither is universally "more efficient" - they excel in different scenarios.
// When BFS is More Efficient
// 1. Finding shortest paths (unweighted graphs)

// BFS guarantees the shortest path
// DFS might find a longer path first

// 2. Target is close to the source

// BFS explores nearby nodes first
// You'll find it quickly without going deep

// 3. Wide, shallow graphs

// BFS naturally suits this structure
// DFS would waste time going unnecessarily deep

// When DFS is More Efficient
// 1. Target is far from source or deep in the graph

// DFS might stumble upon it faster by going deep
// BFS would waste time exploring all shallow levels

// 2. Memory constraints

// DFS uses less memory for wide graphs (only stores current path)
// BFS can use huge amounts of memory storing all nodes at a level

// 3. Detecting cycles or exploring all paths

// DFS is naturally suited for backtracking problems
// More intuitive for recursion-based solutions

// 4. Tall, narrow graphs

// DFS naturally suits this structure

// Time Complexity: Tied
// Both have O(V + E) time complexity - they visit every vertex and edge once, so they're equal in terms of raw traversal speed.
// Space Complexity: Context-Dependent

// BFS: O(V) - worst case stores entire level (bad for wide graphs)
// DFS: O(h) where h = height - stores only current path (bad for deep graphs)

// Bottom Line
// Choose based on your specific problem:

// Need shortest path? → BFS
// Memory constrained with wide graph? → DFS
// Exploring all possibilities/backtracking? → DFS
// Target likely nearby? → BFS
