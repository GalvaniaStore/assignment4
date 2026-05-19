import java.util.*;

public class WeightedGraph<T> {
    private final boolean undirected;
    private final Map<T, Vertex<T>> vertexMap = new HashMap<>();

    public WeightedGraph() {
        this(true);
    }

    public WeightedGraph(boolean undirected) {
        this.undirected = undirected;
    }

    private Vertex<T> getOrCreateVertex(T label) {
        return vertexMap.computeIfAbsent(label, Vertex::new);
    }

    public void addVertex(T v) {
        vertexMap.computeIfAbsent(v, Vertex::new);
    }

    public void addEdge(T source, T dest, double weight) {
        if (source.equals(dest)) return;

        Vertex<T> srcVertex = getOrCreateVertex(source);
        Vertex<T> dstVertex = getOrCreateVertex(dest);

        if (hasEdge(source, dest)) return;

        srcVertex.addWeightedNeighbor(dstVertex, weight);
        if (undirected) {
            dstVertex.addWeightedNeighbor(srcVertex, weight);
        }
    }

    public int getVerticesCount() {
        return vertexMap.size();
    }

    public int getEdgesCount() {
        int count = 0;
        for (Vertex<T> v : vertexMap.values()) {
            count += v.getWeightedNeighborsEntrySet().size();
        }
        if (undirected) count /= 2;
        return count;
    }

    public boolean hasVertex(T v) {
        return vertexMap.containsKey(v);
    }

    public boolean hasEdge(T source, T dest) {
        if (!hasVertex(source) || !hasVertex(dest)) return false;
        Vertex<T> srcVertex = vertexMap.get(source);
        Vertex<T> dstVertex = vertexMap.get(dest);
        return srcVertex.getWeightTo(dstVertex) < Double.POSITIVE_INFINITY;
    }

    public List<T> adjacencyList(T v) {
        if (!hasVertex(v)) return null;
        List<T> neighbors = new ArrayList<>();
        for (Map.Entry<Vertex<T>, Double> entry : vertexMap.get(v).getWeightedNeighborsEntrySet()) {
            neighbors.add(entry.getKey().getData());
        }
        return neighbors;
    }

    Vertex<T> getVertex(T label) {
        return vertexMap.get(label);
    }
}
