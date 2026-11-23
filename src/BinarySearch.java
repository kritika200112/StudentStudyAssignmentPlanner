
import java.util.Comparator;
import java.util.List;

public class BinarySearch {

    public static ProjectTask findByAssignmentId(
            List<ProjectTask> tasks, String targetId) {

        if (tasks == null) {
            throw new IllegalArgumentException(
                    "Task list cannot be null.");
        }

        if (targetId == null || targetId.isBlank()) {
            throw new IllegalArgumentException(
                    "Assignment ID cannot be empty.");
        }

        int low = 0;
        int high = tasks.size() - 1;

        while (low <= high) {
            int middle = low + (high - low) / 2;

            ProjectTask task = tasks.get(middle);

            int comparison = task.getAssignmentId()
                    .compareTo(targetId);

            if (comparison == 0) {
                return task;
            } else if (comparison < 0) {
                low = middle + 1;
            } else {
                high = middle - 1;
            }
        }

        return null;
    }
}
