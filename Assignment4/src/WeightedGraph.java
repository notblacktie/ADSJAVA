import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class WeightedGraph<T> {
    private final boolean undirected;

    private final Map<T, Vertex<T>> vertices;

    public WeightedGraph() {
        this(true);
    }

    public WeightedGraph(boolean undirected) {
        this.undirected = undirected;
        this.vertices = new LinkedHashMap<>();
    }

    public void addVertex(T data) {
        if (hasVertex(data)) {
            return;
        }

        vertices.put(data, new Vertex<>(data));
    }

    public void addEdge(T source, T dest, double weight) {
        if (!hasVertex(source)) {
            addVertex(source);
        }

        if (!hasVertex(dest)) {
            addVertex(dest);
        }

        if (source.equals(dest)) {
            return;
        }

        Vertex<T> sourceVertex = vertices.get(source);
        Vertex<T> destVertex = vertices.get(dest);

        if (sourceVertex.hasAdjacentVertex(destVertex)) {
            return; // no parallel edges
        }

        sourceVertex.addAdjacentVertex(destVertex, weight);

        if (undirected) {
            destVertex.addAdjacentVertex(sourceVertex, weight);
        }
    }

    public int getVerticesCount() {
        return vertices.size();
    }

    public int getEdgesCount() {
        int count = 0;

        for (Vertex<T> vertex : vertices.values()) {
            count += vertex.getAdjacentVertices().size();
        }

        if (undirected) {
            count /= 2;
        }

        return count;
    }

    public boolean hasVertex(T data) {
        return vertices.containsKey(data);
    }

    public boolean hasEdge(T source, T dest) {
        if (!hasVertex(source) || !hasVertex(dest)) {
            return false;
        }

        Vertex<T> sourceVertex = vertices.get(source);
        Vertex<T> destVertex = vertices.get(dest);

        return sourceVertex.hasAdjacentVertex(destVertex);
    }

    public List<T> adjacencyList(T data) {
        if (!hasVertex(data)) {
            return null;
        }

        List<T> result = new ArrayList<>();
        Vertex<T> vertex = vertices.get(data);

        for (Vertex<T> adjacent : vertex.getAdjacentVertices().keySet()) {
            result.add(adjacent.getData());
        }

        return result;
    }

    public double getWeight(T source, T dest) {
        if (!hasEdge(source, dest)) {
            throw new RuntimeException("Edge does not exist");
        }

        Vertex<T> sourceVertex = vertices.get(source);
        Vertex<T> destVertex = vertices.get(dest);

        return sourceVertex.getWeight(destVertex);
    }

    public Iterable<T> getAllVertices() {
        return vertices.keySet();
    }
}