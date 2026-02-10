import java.util.*;

class Edge {
    int src;
    int dest;
    
    public Edge(int s, int d) {
        this.src = s;
        this.dest = d;
    }
}

public class stronglyConnected {
    
    public static void createGraph(ArrayList<Edge>[] graph) {
        for(int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<Edge>();
        }
        
        graph[0].add(new Edge(0, 2));
        graph[0].add(new Edge(0, 3));
        
        graph[1].add(new Edge(1, 0));
        
        graph[2].add(new Edge(2, 1));
        
        graph[3].add(new Edge(3, 4));
    }
    
    // Topological sort using DFS
    public static void topSort(ArrayList<Edge>[] graph, int curr, boolean vis[], Stack<Integer> s) {
        vis[curr] = true;
        
        for(int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            if(!vis[e.dest]) {
                topSort(graph, e.dest, vis, s);
            }
        }
        
        s.push(curr);
    }
    
    // DFS for finding SCCs in transposed graph
    public static void dfs(ArrayList<Edge>[] transpose, int curr, boolean vis[]) {
        vis[curr] = true;
        System.out.print(curr + " ");
        
        for(int i = 0; i < transpose[curr].size(); i++) {
            Edge e = transpose[curr].get(i);
            if(!vis[e.dest]) {
                dfs(transpose, e.dest, vis);
            }
        }
    }
    
    // Kosaraju's Algorithm
    public static void kosaraju(ArrayList<Edge>[] graph, int V) {
        // Step 1: Topological sort
        Stack<Integer> s = new Stack<>();
        boolean vis[] = new boolean[V];
        
        for(int i = 0; i < V; i++) {
            if(!vis[i]) {
                topSort(graph, i, vis, s);
            }
        }
        
        // Step 2: Transpose the graph
        ArrayList<Edge>[] transpose = new ArrayList[V];
        for(int i = 0; i < graph.length; i++) {
            vis[i] = false;
            transpose[i] = new ArrayList<Edge>();
        }
        
        for(int i = 0; i < V; i++) {
            for(int j = 0; j < graph[i].size(); j++) {
                Edge e = graph[i].get(j); // e.src -> e.dest
                transpose[e.dest].add(new Edge(e.dest, e.src)); // reverse edge
            }
        }
        
        // Step 3: DFS on transpose graph in stack order
        while(!s.isEmpty()) {
            int curr = s.pop();
            if(!vis[curr]) {
                System.out.print("SCC -> ");
                dfs(transpose, curr, vis);
                System.out.println();
            }
        }
    }
    
    public static void main(String[] args) {
        int V = 5;
        ArrayList<Edge>[] graph = new ArrayList[V];
        
        createGraph(graph);
        
        System.out.println("Finding Strongly Connected Components:");
        kosaraju(graph, V);
    }
}