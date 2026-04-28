import java.util.ArrayList;

class Main {
  public static void main(String[] args) {
    // 1. Define the vertices (verticies) based on the campus map

    String[] vertices = new String[8];

    vertices[0] = ("Liberal Arts");
    vertices[1] = ("Student Services");
    vertices[2] = ("Health Careers & Sciences");
    vertices[3] = ("Health Technologies Center");
    vertices[4] = ("Recreation Center");
    vertices[5] = ("Technology Learning Center");
    vertices[6] = ("Business & Technology");
    vertices[7] = ("Theatre");

    // 2-Define Edges

    int[][] edges = {
      {0, 1}, {0, 7},
      {1, 0}, {1, 2}, {1, 4}, {1, 5},
      {2, 1}, {2, 3}, {2, 4},
      {3, 2},
      {4, 1}, {4, 2},
      {5, 1},
      {6, 1}, {6, 7},
      {7, 0}, {7, 6}
    };

    // 3. Create the graph (name "graph") using the vertices and edges

    Graph<String> graph = new UnweightedGraph<>(vertices, edges);

    // 4. Perform a depth-first search (name "dfs")(DFS) starting from the "Business & Technology" building
    // 5. Retrieve and print the search order of the DFS traversal

    System.out.println(graph.dfs(6).getSearchOrder());

    // 6. Print the parent-child relationships for each vertex during the DFS traversal
    // 7. Call the printPath method (assuming this method exists in the UnweightedGraph class)
    System.out.println(" ");

    int dfscheck = 6;

      for(int i = 0; i < graph.getSize(); i++){
        if (graph.dfs(dfscheck).getParent(i) != -1){
        System.out.println(" ");
        System.out.print(graph.getVertex(i) + " is the child of " + graph.getVertex(graph.dfs(dfscheck).getParent(i)) + ", ");
      }

        System.out.println(" ");
        graph.dfs(dfscheck).printPath(i);

        System.out.println(" ");
      }

      // 8. Call printTree() to print the entire DFS tree (assuming this method exists in the UnweightedGraph class)

      System.out.println(" ");
      graph.dfs(dfscheck).printTree();

    
  }
}