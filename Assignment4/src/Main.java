public class Main {
    public static void main(String[] args) {
        WeightedGraph<String> graph = new WeightedGraph<>(true);

        fillWithWeights(graph);

        System.out.println("Dijkstra:");
        Search<String> dijkstra = new DijkstraSearch<>(graph, "Almaty");
        outputPath(dijkstra, "Kyzylorda");

        System.out.println("--------------------------------");

        System.out.println("BFS:");
        Search<String> bfs = new BreadthFirstSearch<>(graph, "Almaty");
        outputPath(bfs, "Kyzylorda");

        System.out.println("--------------------------------");

        System.out.println("Vertices count: " + graph.getVerticesCount());
        System.out.println("Edges count: " + graph.getEdgesCount());

        DijkstraSearch<String> dijkstraWithDistance = new DijkstraSearch<>(graph, "Almaty");
        System.out.println("Shortest distance from Almaty to Kyzylorda: "
                + dijkstraWithDistance.distanceTo("Kyzylorda"));
    }

    public static void fillWithWeights(WeightedGraph<String> graph) {
        graph.addEdge("Almaty", "Astana", 2.1);
        graph.addEdge("Shymkent", "Atyrau", 7.8);
        graph.addEdge("Atyrau", "Astana", 7.1);
        graph.addEdge("Almaty", "Shymkent", 7.2);
        graph.addEdge("Shymkent", "Astana", 3.9);
        graph.addEdge("Astana", "Kostanay", 3.5);
        graph.addEdge("Shymkent", "Kyzylorda", 5.4);
    }

    public static void outputPath(Search<String> search, String key) {
        Iterable<String> path = search.pathTo(key);

        if (path == null) {
            System.out.println("No path found");
            return;
        }

        for (String vertex : path) {
            System.out.print(vertex + " -> ");
        }

        System.out.println();
    }
}