import java.util.*;

public class GraphDFS {

    public static void dfs(
        List<List<Integer>> graph,
        int node,
        boolean[] visited
    ) {

        visited[node] = true;
        System.out.print(node + " ");

        for (int neighbor : graph.get(node)) {

            if (!visited[neighbor]) {
                dfs(graph, neighbor, visited);
            }
        }
    }

    public static void main(String[] args) {

        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < 6; i++) {
            graph.add(new ArrayList<>());
        }

        graph.get(0).add(1);
        graph.get(0).add(2);
        graph.get(1).add(3);
        graph.get(1).add(4);
        graph.get(2).add(5);

        boolean[] visited = new boolean[graph.size()];

        System.out.print("DFS: ");
        dfs(graph, 0, visited);
    }
}