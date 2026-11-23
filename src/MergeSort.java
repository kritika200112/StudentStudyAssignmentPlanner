
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MergeSort {

    public static long comparisons = 0;
    public static long copies = 0;
    public static int maximumDepth = 0;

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
        copies = 0;
        maximumDepth = 0;

        List<ProjectTask> sorted = new ArrayList<>(tasks);
        copies += tasks.size();

        mergeSort(sorted, 0, sorted.size() - 1, comparator, 1);

        return sorted;
    }

    private static void mergeSort(
            List<ProjectTask> tasks,
            int left,
            int right,
            Comparator<ProjectTask> comparator,
            int depth) {

        maximumDepth = Math.max(maximumDepth, depth);

        if (left >= right) {
            return;
        }

        int middle = left + (right - left) / 2;

        mergeSort(tasks, left, middle, comparator, depth + 1);
        mergeSort(tasks, middle + 1, right, comparator, depth + 1);

        merge(tasks, left, middle, right, comparator);
    }

    private static void merge(
            List<ProjectTask> tasks,
            int left,
            int middle,
            int right,
            Comparator<ProjectTask> comparator) {

        List<ProjectTask> temporary = new ArrayList<>();

        int i = left;
        int j = middle + 1;

        while (i <= middle && j <= right) {

            comparisons++;

            if (comparator.compare(tasks.get(i), tasks.get(j)) <= 0) {
                temporary.add(tasks.get(i));
                i++;
            } else {
                temporary.add(tasks.get(j));
                j++;
            }

            copies++;
        }

        while (i <= middle) {
            temporary.add(tasks.get(i));
            i++;
            copies++;
        }

        while (j <= right) {
            temporary.add(tasks.get(j));
            j++;
            copies++;
        }

        for (int k = 0; k < temporary.size(); k++) {
            tasks.set(left + k, temporary.get(k));
            copies++;
        }
    }
}

