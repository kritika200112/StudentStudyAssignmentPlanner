import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

public class AssignmentGraphTest {

    private AssignmentGraph createGraph() {
        AssignmentGraph graph = new AssignmentGraph();

        for (int i = 101; i <= 107; i++) {
            graph.addVertex("A" + i);
        }

        graph.addEdge("A101", "A102", 2.0);
        graph.addEdge("A101", "A103", 3.0);
        graph.addEdge("A102", "A104", 1.0);
        graph.addEdge("A103", "A105", 4.0);
        graph.addEdge("A104", "A106", 2.0);
        graph.addEdge("A105", "A106", 1.0);

        return graph;
    }

    // Checks whether the graph rejects an invalid edge.
    private boolean edgeIsRejected(String from, String to, double weight) {
        try {
            graphEdgeCheck(from, to, weight);
            return false;
        } catch (IllegalArgumentException exception) {
            return true;
        }
    }

    private void graphEdgeCheck(String from, String to, double weight) {
        AssignmentGraph graph = createGraph();
        graph.addEdge(from, to, weight);
    }

    @Test
    public void testAddVertex() {
        AssignmentGraph graph = new AssignmentGraph();

        assertTrue(graph.addVertex("A101"));
        assertFalse(graph.addVertex("A101"));
    }

    @Test
    public void testContainsVertex() {
        AssignmentGraph graph = createGraph();

        assertTrue(graph.containsVertex("A101"));
        assertFalse(graph.containsVertex("A999"));
    }

    @Test
    public void testRemoveVertex() {
        AssignmentGraph graph = createGraph();

        assertTrue(graph.removeVertex("A102"));
        assertFalse(graph.containsVertex("A102"));
    }

    @Test
    public void testAddEdge() {
        AssignmentGraph graph = createGraph();

        assertTrue(graph.addEdge("A106", "A107", 2.5));
    }

    @Test
    public void testDuplicateEdgeRejected() {
        AssignmentGraph graph = createGraph();

        assertFalse(graph.addEdge("A101", "A102", 5.0));
    }

    @Test
    public void testSelfLoopRejected() {
        assertTrue(edgeIsRejected("A101", "A101", 1.0));
    }

    @Test
    public void testMissingVertexEdgeRejected() {
        assertTrue(edgeIsRejected("A101", "A999", 1.0));
    }

    @Test
    public void testRemoveEdge() {
        AssignmentGraph graph = createGraph();

        assertTrue(graph.removeEdge("A101", "A102"));
        assertFalse(graph.containsEdge("A101", "A102"));
    }

    @Test
    public void testGetNeighbors() {
        AssignmentGraph graph = createGraph();

        assertEquals(
                Arrays.asList("A102", "A103"),
                graph.getNeighbors("A101")
        );
    }

    @Test
    public void testGetEdgeWeight() {
        AssignmentGraph graph = createGraph();

        assertEquals(2.0, graph.getEdgeWeight("A101", "A102"));
    }

    @Test
    public void testVertexAndEdgeCounts() {
        AssignmentGraph graph = createGraph();

        assertEquals(7, graph.getVertexCount());
        assertEquals(6, graph.getEdgeCount());
    }

    @Test
    public void testIsEmptyAndClear() {
        AssignmentGraph graph = createGraph();

        assertFalse(graph.isEmpty());

        graph.clear();

        assertTrue(graph.isEmpty());
        assertEquals(0, graph.getVertexCount());
    }

    @Test
    public void testBreadthFirstSearchOrder() {
        AssignmentGraph graph = createGraph();

        assertEquals(
                Arrays.asList("A101", "A102", "A103", "A104", "A105", "A106"),
                GraphTraversal.bfs(graph, "A101")
        );
    }

    @Test
    public void testDepthFirstSearchOrder() {
        AssignmentGraph graph = createGraph();

        assertEquals(
                Arrays.asList("A101", "A102", "A104", "A106", "A103", "A105"),
                GraphTraversal.dfs(graph, "A101")
        );
    }

    @Test
    public void testIsolatedVertexTraversal() {
        AssignmentGraph graph = createGraph();

        assertEquals(
                Collections.singletonList("A107"),
                GraphTraversal.bfs(graph, "A107")
        );
    }

    @Test
    public void testReachability() {
        AssignmentGraph graph = createGraph();

        assertTrue(GraphTraversal.isReachable(graph, "A101", "A106"));
        assertFalse(GraphTraversal.isReachable(graph, "A101", "A107"));
    }

    @Test
    public void testFindPath() {
        AssignmentGraph graph = createGraph();

        assertEquals(
                Arrays.asList("A101", "A102", "A104", "A106"),
                GraphTraversal.findPath(graph, "A101", "A106")
        );
    }

    @Test
    public void testUnreachablePathIsEmpty() {
        AssignmentGraph graph = createGraph();

        assertTrue(
                GraphTraversal.findPath(graph, "A101", "A107").isEmpty()
        );
    }

    @Test
    public void testCycleTraversal() {
        AssignmentGraph graph = new AssignmentGraph();

        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");

        graph.addEdge("A", "B", 1.0);
        graph.addEdge("B", "C", 1.0);
        graph.addEdge("C", "A", 1.0);

        assertEquals(
                Arrays.asList("A", "B", "C"),
                GraphTraversal.bfs(graph, "A")
        );
    }

    @Test
    public void testGraphStructureIsValid() {
        AssignmentGraph graph = createGraph();

        assertTrue(graph.hasValidStructure());
    }
}
