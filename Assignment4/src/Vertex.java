import java.util.LinkedHashMap;
import java.util.Map;


public class Vertex<T> {
    private T data;
    private Map<Vertex<T>, Double> adjacentVertices;

    public Vertex(T data) {
        this.data = data;
        this.adjacentVertices = new LinkedHashMap<>();
    }

    public void addAdjacentVertex(Vertex<T> destination, double weight) {
        adjacentVertices.put(destination, weight);
    }

    public T getData() {
        return data;
    }

    public Map<Vertex<T>, Double> getAdjacentVertices() {
        return adjacentVertices;
    }

    public boolean hasAdjacentVertex(Vertex<T> destination) {
        return adjacentVertices.containsKey(destination);
    }

    public double getWeight(Vertex<T> destination) {
        Double weight = adjacentVertices.get(destination);

        if (weight == null) {
            throw new RuntimeException("Edge does not exist");
        }

        return weight;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Vertex<?>)) {
            return false;
        }

        Vertex<?> other = (Vertex<?>) obj;

        if (data == null) {
            return other.data == null;
        }

        return data.equals(other.data);
    }

    @Override
    public int hashCode() {
        if (data == null) {
            return 0;
        }

        return data.hashCode();
    }

    @Override
    public String toString() {
        return String.valueOf(data);
    }
}