import java.util.*;

public class UnweightedGraph<T> {
    private final boolean undirected;
    private final Map<T, Vertex<T>> vertexMap = new HashMap<>();

    public UnweightedGraph() {
        this(true);
    }

    public UnweightedGraph(boolean undirected) {
        this.undirected = undirected;
    }

    private Vertex<T> getOrCreateVertex(T label) {
        return vertexMap.computeIfAbsent(label, Vertex::new);
    }

    public void addVertex(T v) {
        vertexMap.computeIfAbsent(v, Vertex::new);
    }

    public void addEdge(T source, T dest) {
        if (source.equals(dest)) return;

        Vertex<T> srcVertex = getOrCreateVertex(source);
        Vertex<T> dstVertex = getOrCreateVertex(dest);

        if (hasEdge(source, dest)) return;

        srcVertex.addUnweightedNeighbor(dstVertex);
        if (undirected) {
            dstVertex.addUnweightedNeighbor(srcVertex);
        }
    }

    public int getVerticesCount() {
        return vertexMap.size();
    }

    public int getEdgesCount() {
        int count = 0;
        for (Vertex<T> v : vertexMap.values()) {
            count += v.getUnweightedNeighbors().size();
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
        return srcVertex.getUnweightedNeighbors().contains(dstVertex);
    }

    public List<T> adjacencyList(T v) {
        if (!hasVertex(v)) return null;
        List<T> neighbors = new ArrayList<>();
        for (Vertex<T> neighbor : vertexMap.get(v).getUnweightedNeighbors()) {
            neighbors.add(neighbor.getData());
        }
        return neighbors;
    }

    // package‑private helper for search algorithms
    Vertex<T> getVertex(T label) {
        return vertexMap.get(label);
    }
}

