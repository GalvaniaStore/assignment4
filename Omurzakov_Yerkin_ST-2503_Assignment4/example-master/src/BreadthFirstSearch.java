import java.util.*;

public class BreadthFirstSearch<T> extends Search<T> {
    public BreadthFirstSearch(UnweightedGraph<T> graph, T source) {
        super(source);
        bfs(graph, source);
    }

    private void bfs(UnweightedGraph<T> graph, T current) {
        marked.add(current);
        Queue<T> queue = new LinkedList<>();
        queue.add(current);

        while (!queue.isEmpty()) {
            T v = queue.remove();
            for (T neighbor : graph.adjacencyList(v)) {
                if (!marked.contains(neighbor)) {
                    marked.add(neighbor);
                    edgeTo.put(neighbor, v);
                    queue.add(neighbor);
                }
            }
        }
    }
}

