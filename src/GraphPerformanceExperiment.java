import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

public class GraphPerformanceExperiment {

    private static final int[] SIZES = {
            100, 250, 500, 750, 1000
    };

    private static final int TRIALS = 3;

    private static AssignmentGraph createGraph(
            int vertices, boolean dense, long seed) {

        AssignmentGraph graph = new AssignmentGraph();

        for (int i = 0; i < vertices; i++) {
            graph.addVertex("A" + i);
        }

        // Ensure every vertex is reachable from the first vertex.
        for (int i = 0; i < vertices - 1; i++) {
            graph.addEdge("A" + i, "A" + (i + 1), 1.0);
        }

        Random random = new Random(seed);

        int targetEdges;

        if (dense) {
            targetEdges = vertices * (vertices - 1) / 10;
        } else {
            targetEdges = vertices * 2;
        }

        while (graph.getEdgeCount() < targetEdges) {
            int from = random.nextInt(vertices);
            int to = random.nextInt(vertices);

            if (from != to) {
                graph.addEdge(
                        "A" + from,
                        "A" + to,
                        1.0 + random.nextDouble()
                );
            }
        }

        return graph;
    }

    public static void main(String[] args) {

        String fileName = "graph_performance_results.csv";

        try (PrintWriter writer =
                     new PrintWriter(new FileWriter(fileName))) {

            writer.println(
                    "GraphType,Vertices,Edges,Trial,BFS_Nanoseconds,DFS_Nanoseconds"
            );

            for (int size : SIZES) {

                for (boolean dense : new boolean[]{false, true}) {

                    String graphType = dense ? "Dense" : "Sparse";

                    for (int trial = 1; trial <= TRIALS; trial++) {

                        AssignmentGraph graph = createGraph(
                                size,
                                dense,
                                42L + size + trial
                        );

                        long bfsStart = System.nanoTime();

                        GraphTraversal.bfs(graph, "A0");

                        long bfsTime =
                                System.nanoTime() - bfsStart;

                        long dfsStart = System.nanoTime();

                        GraphTraversal.dfs(graph, "A0");

                        long dfsTime =
                                System.nanoTime() - dfsStart;

                        writer.println(
                                graphType + "," +
                                        size + "," +
                                        graph.getEdgeCount() + "," +
                                        trial + "," +
                                        bfsTime + "," +
                                        dfsTime
                        );

                        System.out.println(
                                graphType +
                                        " graph | Vertices: " + size +
                                        " | Edges: " + graph.getEdgeCount() +
                                        " | Trial: " + trial +
                                        " | BFS: " + bfsTime + " ns" +
                                        " | DFS: " + dfsTime + " ns"
                        );
                    }
                }
            }

            System.out.println("\nPerformance experiment completed.");
            System.out.println("CSV file created: " + fileName);

        } catch (IOException exception) {
            System.out.println(
                    "Error writing performance results: "
                            + exception.getMessage()
            );
        }
    }
}

