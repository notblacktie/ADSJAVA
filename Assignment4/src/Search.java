import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;

public class Search<T> {
    protected Set<T> marked;
    protected Map<T, T> edgeTo;
    protected final T source;

    public Search(T source) {
        this.source = source;
        this.marked = new HashSet<>();
        this.edgeTo = new HashMap<>();
    }

    public boolean hasPathTo(T vertex) {
        return marked.contains(vertex);
    }

    public Iterable<T> pathTo(T vertex) {
        if (!hasPathTo(vertex)) {
            return null;
        }

        LinkedList<T> path = new LinkedList<>();

        for (T current = vertex; !current.equals(source); current = edgeTo.get(current)) {
            path.push(current);
        }

        path.push(source);

        return path;
    }
}