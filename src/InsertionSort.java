
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class InsertionSort {

    public static long comparisons = 0;
    public static long shifts = 0;
    public static long copies = 0;

    public static List<ProjectTask> sort(
            List<ProjectTask> tasks,
            Comparator<ProjectTask> comparator) {

        if (tasks == null) {
            throw new IllegalArgumentException("Task list cannot be null.");
        }

        if (comparator == null) {
            throw new IllegalArgumentException("Comparator cannot be null.");
        }

        comparisons = 0;
        shifts = 0;
        copies = 0;

        List<ProjectTask> sorted = new ArrayList<>(tasks);
        copies += tasks.size();

        for (int i = 1; i < sorted.size(); i++) {

            ProjectTask current = sorted.get(i);
            int j = i - 1;

            while (j >= 0) {

                comparisons++;

                if (comparator.compare(sorted.get(j), current) <= 0) {
                    break;
                }

                sorted.set(j + 1, sorted.get(j));
                shifts++;
                j--;
            }

            sorted.set(j + 1, current);
            copies++;
        }

        return sorted;
    }
}
