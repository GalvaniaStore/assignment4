import java.util.*;

public class DijkstraSearch<T> extends Search<T> {
    private final Set<T> unsettledNodes;
    private final Map<T, Double> distances;
    private final WeightedGraph<T> graph;

    public DijkstraSearch(WeightedGraph<T> graph, T source) {
        super(source);
        this.graph = graph;
        this.unsettledNodes = new HashSet<>();
        this.distances = new HashMap<>();
        dijkstra();
    }

    private void dijkstra() {
        distances.put(source, 0.0);
        unsettledNodes.add(source);

        while (!unsettledNodes.isEmpty()) {
            T currentNode = getVertexWithMinimumWeight(unsettledNodes);
            marked.add(currentNode);
            unsettledNodes.remove(currentNode);

            Vertex<T> currentVertex = graph.getVertex(currentNode);
            if (currentVertex == null) continue;

            for (Map.Entry<Vertex<T>, Double> entry : currentVertex.getWeightedNeighborsEntrySet()) {
                T neighborLabel = entry.getKey().getData();
                double edgeWeight = entry.getValue();
                double newDistance = getShortestDistance(currentNode) + edgeWeight;

                if (getShortestDistance(neighborLabel) > newDistance) {
                    distances.put(neighborLabel, newDistance);
                    edgeTo.put(neighborLabel, currentNode);
                    unsettledNodes.add(neighborLabel);
                }
            }
        }
    }

    private T getVertexWithMinimumWeight(Set<T> vertices) {
        T minVertex = null;
        for (T vertex : vertices) {
            if (minVertex == null || getShortestDistance(vertex) < getShortestDistance(minVertex)) {
                minVertex = vertex;
            }
        }
        return minVertex;
    }

    private double getShortestDistance(T destination) {
        return distances.getOrDefault(destination, Double.MAX_VALUE);
    }
}

