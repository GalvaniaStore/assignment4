import java.util.*;

public class Vertex<T> {
    private final T data;
    private final List<Vertex<T>> unweightedNeighbors;
    private final Map<Vertex<T>, Double> weightedNeighbors;

    public Vertex(T data) {
        this.data = data;
        this.unweightedNeighbors = new ArrayList<>();
        this.weightedNeighbors = new HashMap<>();
    }

    public T getData() {
        return data;
    }

    public void addUnweightedNeighbor(Vertex<T> neighbor) {
        if (!unweightedNeighbors.contains(neighbor)) {
            unweightedNeighbors.add(neighbor);
        }
    }

    public List<Vertex<T>> getUnweightedNeighbors() {
        return Collections.unmodifiableList(unweightedNeighbors);
    }

    public void addWeightedNeighbor(Vertex<T> neighbor, double weight) {
        weightedNeighbors.put(neighbor, weight);
    }

    public Set<Map.Entry<Vertex<T>, Double>> getWeightedNeighborsEntrySet() {
        return weightedNeighbors.entrySet();
    }

    public double getWeightTo(Vertex<T> neighbor) {
        return weightedNeighbors.getOrDefault(neighbor, Double.POSITIVE_INFINITY);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vertex<?> vertex = (Vertex<?>) o;
        return Objects.equals(data, vertex.data);
    }

    @Override
    public int hashCode() {
        return Objects.hash(data);
    }

    @Override
    public String toString() {
        return data.toString();
    }
}
