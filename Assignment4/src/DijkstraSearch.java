import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class DijkstraSearch<T> extends Search<T> {
    private final Set<T> unsettledVertices;
    private final Map<T, Double> distances;
    private final WeightedGraph<T> graph;

    public DijkstraSearch(WeightedGraph<T> graph, T source) {
        super(source);
        this.graph = graph;
        this.unsettledVertices = new HashSet<>();
        this.distances = new HashMap<>();

        dijkstra();
    }

    private void dijkstra() {
        distances.put(source, 0.0);
        unsettledVertices.add(source);

        while (!unsettledVertices.isEmpty()) {
            T current = getVertexWithMinimumDistance(unsettledVertices);

            unsettledVertices.remove(current);
            marked.add(current);

            for (T neighbor : graph.adjacencyList(current)) {
                double newDistance = getShortestDistance(current) + graph.getWeight(current, neighbor);

                if (newDistance < getShortestDistance(neighbor)) {
                    distances.put(neighbor, newDistance);
                    edgeTo.put(neighbor, current);
                    unsettledVertices.add(neighbor);
                }
            }
        }
    }

    private T getVertexWithMinimumDistance(Set<T> vertices) {
        T minimum = null;

        for (T vertex : vertices) {
            if (minimum == null) {
                minimum = vertex;
            } else if (getShortestDistance(vertex) < getShortestDistance(minimum)) {
                minimum = vertex;
            }
        }

        return minimum;
    }

    private double getShortestDistance(T vertex) {
        Double distance = distances.get(vertex);

        if (distance == null) {
            return Double.MAX_VALUE;
        }

        return distance;
    }

    public double distanceTo(T vertex) {
        return getShortestDistance(vertex);
    }
}