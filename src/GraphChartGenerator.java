import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class GraphChartGenerator {

    private static final int WIDTH = 1000;
    private static final int HEIGHT = 650;

    private static final int[] VERTICES = {
            100, 250, 500, 750, 1000
    };

    private static final double[] SPARSE_BFS = {
            0.785069, 0.190208, 0.923083, 0.460417, 0.274681
    };

    private static final double[] SPARSE_DFS = {
            0.560903, 0.132250, 0.415833, 0.109514, 0.207570
    };

    private static final double[] DENSE_BFS = {
            0.428806, 1.071055, 8.624500, 6.726945, 13.743986
    };

    private static final double[] DENSE_DFS = {
            0.420181, 1.048014, 4.668764, 4.437444, 6.546125
    };

    public static void main(String[] args) throws Exception {

        drawChart(
                "BFS and DFS Performance - Sparse Graphs",
                SPARSE_BFS,
                SPARSE_DFS,
                1.0,
                "sparse_graph_performance.png"
        );

        drawChart(
                "BFS and DFS Performance - Dense Graphs",
                DENSE_BFS,
                DENSE_DFS,
                15.0,
                "dense_graph_performance.png"
        );

        System.out.println("Both performance charts created successfully!");
    }

    private static void drawChart(
            String title,
            double[] bfs,
            double[] dfs,
            double maxY,
            String filename
    ) throws Exception {

        BufferedImage image = new BufferedImage(
                WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB
        );

        Graphics2D g = image.createGraphics();

        g.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        g.setColor(Color.WHITE);
        g.fillRect(0, 0, WIDTH, HEIGHT);

        int left = 110;
        int right = 900;
        int top = 110;
        int bottom = 500;

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 23));
        g.drawString(title, 150, 55);

        g.setFont(new Font("Arial", Font.PLAIN, 15));
        g.drawString(
                "Average Execution Time (milliseconds)",
                300, 90
        );

        // Draw horizontal grid lines and Y-axis labels
        for (int i = 0; i <= 5; i++) {

            int y = bottom - (i * (bottom - top) / 5);
            double value = maxY * i / 5.0;

            g.setColor(new Color(220, 220, 220));
            g.drawLine(left, y, right, y);

            g.setColor(Color.BLACK);
            g.drawString(
                    String.format("%.1f", value),
                    55, y + 5
            );
        }

        // Draw axes
        g.setColor(Color.BLACK);
        g.drawLine(left, top, left, bottom);
        g.drawLine(left, bottom, right, bottom);

        // Draw X-axis labels
        g.setFont(new Font("Arial", Font.PLAIN, 14));

        for (int i = 0; i < VERTICES.length; i++) {

            int x = left + i * (right - left) / 4;

            g.drawLine(x, bottom, x, bottom + 6);

            g.drawString(
                    String.valueOf(VERTICES[i]),
                    x - 15,
                    bottom + 25
            );
        }

        g.drawString(
                "Number of Vertices",
                420,
                565
        );

        drawLine(g, bfs, maxY, left, right, top, bottom,
                new Color(35, 105, 190));

        drawLine(g, dfs, maxY, left, right, top, bottom,
                new Color(220, 110, 35));

        // Legend
        g.setFont(new Font("Arial", Font.BOLD, 15));

        g.setColor(new Color(35, 105, 190));
        g.drawLine(350, 610, 390, 610);
        g.drawString("BFS", 400, 615);

        g.setColor(new Color(220, 110, 35));
        g.drawLine(500, 610, 540, 610);
        g.drawString("DFS", 550, 615);

        g.dispose();

        ImageIO.write(image, "png", new File(filename));

        System.out.println("Created: " + filename);
    }

    private static void drawLine(
            Graphics2D g,
            double[] values,
            double maxY,
            int left,
            int right,
            int top,
            int bottom,
            Color color
    ) {

        g.setColor(color);
        g.setStroke(new BasicStroke(3));

        for (int i = 0; i < values.length; i++) {

            int x = left + i * (right - left) / 4;

            int y = bottom -
                    (int) (values[i] / maxY * (bottom - top));

            g.fillOval(x - 6, y - 6, 12, 12);

            if (i > 0) {

                int previousX =
                        left + (i - 1) * (right - left) / 4;

                int previousY = bottom -
                        (int) (values[i - 1] / maxY * (bottom - top));

                g.drawLine(previousX, previousY, x, y);
            }
        }
    }
}
