import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class AssignmentGraph {

    // Adjacency list: assignment ID -> connected assignments and weights
    private final Map<String, Map<String, Double>> adjacencyList;

    public AssignmentGraph() {
        adjacencyList = new LinkedHashMap<>();
    }

    // Add a vertex
    public boolean addVertex(String assignmentId) {
        validateId(assignmentId);

        if (adjacencyList.containsKey(assignmentId)) {
            return false;
        }

        adjacencyList.put(assignmentId, new LinkedHashMap<>());
        return true;
    }

    // Check whether a vertex exists
    public boolean containsVertex(String assignmentId) {
        validateId(assignmentId);
        return adjacencyList.containsKey(assignmentId);
    }

    // Remove a vertex and all edges connected to it
    public boolean removeVertex(String assignmentId) {
        validateId(assignmentId);

        if (!adjacencyList.containsKey(assignmentId)) {
            return false;
        }

        adjacencyList.remove(assignmentId);

        for (Map<String, Double> neighbors : adjacencyList.values()) {
            neighbors.remove(assignmentId);
        }

        return true;
    }

    // Add a directed weighted edge
    public boolean addEdge(String from, String to, double weight) {
        validateId(from);
        validateId(to);

        if (weight <= 0 || Double.isNaN(weight)
                || Double.isInfinite(weight)) {
            throw new IllegalArgumentException(
                    "Edge weight must be a positive finite number.");
        }

        if (!adjacencyList.containsKey(from)
                || !adjacencyList.containsKey(to)) {
            throw new IllegalArgumentException(
                    "Both vertices must exist before adding an edge.");
        }

        if (from.equals(to)) {
            throw new IllegalArgumentException(
                    "Self-loops are not allowed.");
        }

        Map<String, Double> neighbors = adjacencyList.get(from);

        if (neighbors.containsKey(to)) {
            return false;
        }

        neighbors.put(to, weight);
        return true;
    }

    // Check whether an edge exists
    public boolean containsEdge(String from, String to) {
        validateId(from);
        validateId(to);

        return adjacencyList.containsKey(from)
                && adjacencyList.get(from).containsKey(to);
    }

    // Remove a directed edge
    public boolean removeEdge(String from, String to) {
        validateId(from);
        validateId(to);

        if (!adjacencyList.containsKey(from)) {
            return false;
        }

        return adjacencyList.get(from).remove(to) != null;
    }

    // Get neighboring assignment IDs
    public List<String> getNeighbors(String assignmentId) {
        validateExistingVertex(assignmentId);

        return Collections.unmodifiableList(
                new ArrayList<>(
                        adjacencyList.get(assignmentId).keySet()));
    }

    // Get the weight of an edge
    public double getEdgeWeight(String from, String to) {
        validateId(from);
        validateId(to);

        if (!containsEdge(from, to)) {
            throw new IllegalArgumentException(
                    "Edge does not exist.");
        }

        return adjacencyList.get(from).get(to);
    }

    // Get all vertex IDs
    public List<String> getVertices() {
        return Collections.unmodifiableList(
                new ArrayList<>(adjacencyList.keySet()));
    }

    // Count vertices
    public int getVertexCount() {
        return adjacencyList.size();
    }

    // Count directed edges
    public int getEdgeCount() {
        int count = 0;

        for (Map<String, Double> neighbors : adjacencyList.values()) {
            count += neighbors.size();
        }

        return count;
    }

    // Check whether the graph is empty
    public boolean isEmpty() {
        return adjacencyList.isEmpty();
    }

    // Remove all vertices and edges
    public void clear() {
        adjacencyList.clear();
    }

    // Check graph structure
    public boolean hasValidStructure() {
        for (String vertex : adjacencyList.keySet()) {
            Map<String, Double> neighbors = adjacencyList.get(vertex);

            for (Map.Entry<String, Double> edge
                    : neighbors.entrySet()) {

                if (!adjacencyList.containsKey(edge.getKey())) {
                    return false;
                }

                if (vertex.equals(edge.getKey())) {
                    return false;
                }

                double weight = edge.getValue();

                if (weight <= 0 || !Double.isFinite(weight)) {
                    return false;
                }
            }
        }

        return true;
    }

    private void validateExistingVertex(String assignmentId) {
        validateId(assignmentId);

        if (!adjacencyList.containsKey(assignmentId)) {
            throw new IllegalArgumentException(
                    "Assignment not found: " + assignmentId);
        }
    }

    private void validateId(String assignmentId) {
        if (assignmentId == null || assignmentId.isBlank()) {
            throw new IllegalArgumentException(
                    "Assignment ID cannot be empty.");
        }
    }
}

