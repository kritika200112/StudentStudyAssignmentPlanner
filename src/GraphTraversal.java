import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class GraphTraversal {

    private GraphTraversal() {
    }

    // Breadth-First Search
    public static List<String> bfs(
            AssignmentGraph graph, String start) {

        validateStart(graph, start);

        List<String> result = new ArrayList<>();
        Set<String> visited = new HashSet<>();
        Deque<String> queue = new ArrayDeque<>();

        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            String current = queue.remove();
            result.add(current);

            for (String neighbor : graph.getNeighbors(current)) {
                if (visited.add(neighbor)) {
                    queue.add(neighbor);
                }
            }
        }

        return result;
    }

    // Depth-First Search
    public static List<String> dfs(
            AssignmentGraph graph, String start) {

        validateStart(graph, start);

        List<String> result = new ArrayList<>();
        Set<String> visited = new HashSet<>();

        dfsHelper(graph, start, visited, result);

        return result;
    }

    private static void dfsHelper(
            AssignmentGraph graph,
            String current,
            Set<String> visited,
            List<String> result) {

        visited.add(current);
        result.add(current);

        for (String neighbor : graph.getNeighbors(current)) {
            if (!visited.contains(neighbor)) {
                dfsHelper(graph, neighbor, visited, result);
            }
        }
    }

    // Check whether a destination can be reached
    public static boolean isReachable(
            AssignmentGraph graph,
            String start,
            String destination) {

        validateStart(graph, start);

        if (!graph.containsVertex(destination)) {
            throw new IllegalArgumentException(
                    "Destination does not exist: " + destination);
        }

        return bfs(graph, start).contains(destination);
    }

    // Find a path using BFS (shortest path by number of edges)
    public static List<String> findPath(
            AssignmentGraph graph,
            String start,
            String destination) {

        validateStart(graph, start);

        if (!graph.containsVertex(destination)) {
            throw new IllegalArgumentException(
                    "Destination does not exist: " + destination);
        }

        Map<String, String> predecessors = new LinkedHashMap<>();
        Set<String> visited = new HashSet<>();
        Deque<String> queue = new ArrayDeque<>();

        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            String current = queue.remove();

            if (current.equals(destination)) {
                break;
            }

            for (String neighbor : graph.getNeighbors(current)) {
                if (visited.add(neighbor)) {
                    predecessors.put(neighbor, current);
                    queue.add(neighbor);
                }
            }
        }

        if (!visited.contains(destination)) {
            return Collections.emptyList();
        }

        List<String> path = new ArrayList<>();
        String current = destination;

        while (current != null) {
            path.add(current);

            if (current.equals(start)) {
                break;
            }

            current = predecessors.get(current);
        }

        Collections.reverse(path);
        return path;
    }

    private static void validateStart(
            AssignmentGraph graph, String start) {

        if (graph == null) {
            throw new IllegalArgumentException(
                    "Graph cannot be null.");
        }

        if (start == null || start.isBlank()) {
            throw new IllegalArgumentException(
                    "Starting assignment ID cannot be empty.");
        }

        if (!graph.containsVertex(start)) {
            throw new IllegalArgumentException(
                    "Starting assignment does not exist: " + start);
        }
    }
}
