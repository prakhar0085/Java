import java.util.*;

class creation{
    static class Edge{
        int src;
        int dest;
        int wt;
        public Edge(int s , int d , int w){
            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }

    public static void main(String[] args) {
           
        //      (5)
        // 0--------------1
        //               / \    
        //              /   \
        //      (1)    /     \  (3)
        //            /       \
        //           2---------3
        //           |   (1)
        //           |
        //     (2)   |
        //           |
        //           4

        int V = 5;    // 
        //int[] arr = new arr[v];
        ArrayList<Edge>[] graph = new ArrayList[V];  // null --> empty arraylist
        
        // initialise undefined list to empty arraylist 
        for(int i = 0 ; i < V ; i++){
            graph[i] = new ArrayList<>();
        }

        

        // 0 - vertex
        graph[0].add(new Edge(0 , 1 , 5));

        //1 - vertex
        graph[1].add(new Edge(1 , 0 , 5));
        graph[1].add(new Edge(1 , 2 , 1));
        graph[1].add(new Edge(1 , 3 , 3));

        //2 - vertex
        graph[2].add(new Edge(2 , 1 , 2));
        graph[2].add(new Edge(2 , 3 , 1));
        graph[2].add(new Edge(2 , 4 , 4));

        // 3- vertex
        graph[3].add(new Edge(3 , 1 , 3));
        graph[3].add(new Edge(3 , 2 , 1));

        //4 - vertex
        graph[4].add(new Edge(4 , 2 , 2));


        // que --> 2's neighbours
        for(int i = 0 ; i < graph[2].size(); i++){
            Edge e = graph[2].get(i);  // src , dt , wt
            System.out.println(e.dest);
        }

      
           
    }
}


//for every vertex a list will be stored (src , dest , weight) and in this list edge will be stroed 
// so whatever the size of vertex that will be the size of array 



// The Edge class is declared as static because it's a nested class (a class inside another class), and making it static has important implications:
// Why Static is Used Here

// No dependency on outer class instance: A static nested class doesn't need an instance of the outer class (creation) to be created. Since Edge objects represent graph edges and don't need access to any instance variables or methods of creation, making it static is appropriate.
// Memory efficiency: Static nested classes don't hold a hidden reference to the outer class instance, which saves memory.
// Can be instantiated independently: You can create Edge objects without first creating a creation object:

//   // This works because Edge is static
//    new Edge(0, 1, 5);
   
//    // If Edge were non-static, you'd need:
//    // creation c = new creation();
//    // c.new Edge(0, 1, 5);  // awkward!
// When to Use Static vs Non-Static Nested Classes
// Use static (like your code) when:

// The nested class doesn't need access to the outer class's instance members
// It's logically grouped with the outer class but operates independently
// You want cleaner, more efficient code

// Use non-static (inner class) when:

// The nested class needs to access instance variables/methods of the outer class
// Each instance is logically tied to an outer class instance

// In Your Case
// Since Edge is just a data container (source, destination, weight) and doesn't interact with any instance state of the creation class, static is the right choice. It makes your code cleaner and more efficient!
// The Edge class works as a standalone blueprint for creating edge objects, which is exactly what you need for your graph implementation.
// Static kyun hai?
// Edge class ko static isliye banaya hai kyunki:
// 1. Seedha use kar sakte ho
//  Static hai toh seedha bana sakte ho
// new Edge(0, 1, 5);  ✅ Ye kaam karega

// // Agar static NAHI hota toh pehle creation ka object banana padta
// creation c = new creation();
// c.new Edge(0, 1, 5);  // Ye jaada complicated hai
// 2. Edge ko creation class ki zarurat nahi

// Edge class ko sirf teen cheezein chahiye: src, dest, wt
// Isko creation class ke kisi variable ya method ki zarurat nahi
// Toh kyun unnecessary connection rakhen? Isliye static banaya

// 3. Example se samjho:
//  Tumhare code mein dekho - main() method ke andar:
// graph[0].add(new Edge(0, 1, 5));
//            //  ↑
//            // Seedha Edge bana rahe ho
//            // Agar static nahi hota toh error aata!
// Simple Rule:

// Static = Independent class, bahar se bhi use kar sakte ho
// Non-static = Outer class ke saath attached, uske bina kaam nahi karega

// Tumhare graph mein Edge ek alag cheez hai jo independently kaam kar sakti hai, isliye static perfect hai!
