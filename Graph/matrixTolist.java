// Converting Matrix to Adjacency List
// Original Matrix:
// text
// isConnected Matrix:
//      0  1  2  3
//   0 [1, 1, 0, 0]
//   1 [1, 1, 1, 0]
//   2 [0, 1, 1, 0]
//   3 [0, 0, 0, 1]
// What the code does:
// java
// for (int i = 0; i < n; i++) {
//     for (int j = 0; j < n; j++) {
//         if (isConnected[i][j] == 1 && i != j) {
//             graph[i].add(new Edge(i, j));
//         }
//     }
// }
// 🎯 Step-by-Step Execution
// When i = 0:
// text
// Row 0: [1, 1, 0, 0]
// j=0: isConnected[0][0]=1 but i==j → Skip (no self-connections)

// j=1: isConnected[0][1]=1 AND i≠j → Add Edge(0,1)

// j=2: isConnected[0][2]=0 → Skip

// j=3: isConnected[0][3]=0 → Skip

// Result: graph[0] = [Edge(0,1)]

// When i = 1:
// text
// Row 1: [1, 1, 1, 0]
// j=0: isConnected[1][0]=1 AND i≠j → Add Edge(1,0)

// j=1: isConnected[1][1]=1 but i==j → Skip

// j=2: isConnected[1][2]=1 AND i≠j → Add Edge(1,2)

// j=3: isConnected[1][3]=0 → Skip

// Result: graph[1] = [Edge(1,0), Edge(1,2)]

// When i = 2:
// text
// Row 2: [0, 1, 1, 0]
// j=0: isConnected[2][0]=0 → Skip

// j=1: isConnected[2][1]=1 AND i≠j → Add Edge(2,1)

// j=2: isConnected[2][2]=1 but i==j → Skip

// j=3: isConnected[2][3]=0 → Skip

// Result: graph[2] = [Edge(2,1)]

// When i = 3:
// text
// Row 3: [0, 0, 0, 1]
// j=0: isConnected[3][0]=0 → Skip

// j=1: isConnected[3][1]=0 → Skip

// j=2: isConnected[3][2]=0 → Skip

// j=3: isConnected[3][3]=1 but i==j → Skip

// Result: graph[3] = [] (empty - no connections to other cities)

// 🗺️ Final Graph Structure
// text
// graph[0] = [Edge(0→1)]
// graph[1] = [Edge(1→0), Edge(1→2)]  
// graph[2] = [Edge(2→1)]
// graph[3] = []
// Visual Representation:

// text
//     0 ←───→ 1 ←───→ 2      3
//             │             (isolated)
//             │
//             └─────────┘
// 🤔 Why i != j?
// The condition i != j prevents self-loops - cities connecting to themselves.

// In the matrix, the diagonal [0,0], [1,1], [2,2], [3,3] always equals 1 because:

// Every city is connected to itself by definition

// But this doesn't help us find provinces (we care about connections BETWEEN different cities)

// Without i != j, we'd get useless edges like:

// Edge(0,0), Edge(1,1), Edge(2,2), Edge(3,3)

// These would waste memory and processing time without adding any value! 🚫

// 💡 Key Insight
// This conversion transforms the matrix representation:

// text
// [1,1,0,0]
// [1,1,1,0]  
// [0,1,1,0]
// [0,0,0,1]
// Into an adjacency list representation:

// text
// 0: [1]
// 1: [0, 2]  
// 2: [1]
// 3: []