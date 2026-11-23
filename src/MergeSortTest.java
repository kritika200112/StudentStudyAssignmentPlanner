import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MergeSortTest {

    private List<ProjectTask> createTasks() {
        List<ProjectTask> tasks = new ArrayList<>();

        tasks.add(new ProjectTask("A103", "Geology Lab", "GOL 105", "2026-11-03", 3, false));
        tasks.add(new ProjectTask("A101", "Math Homework", "MTH 264", "2026-11-01", 1, false));
        tasks.add(new ProjectTask("A102", "Java Project", "CSC 223", "2026-11-02", 2, false));

        return tasks;
    }

    @Test
    void sortsTasksByAssignmentId() {
        List<ProjectTask> sorted = MergeSort.sort(
                createTasks(), TaskComparators.BY_ASSIGNMENT_ID);

        assertEquals("A101", sorted.get(0).getAssignmentId());
        assertEquals("A102", sorted.get(1).getAssignmentId());
        assertEquals("A103", sorted.get(2).getAssignmentId());
    }

    @Test
    void sortsTasksByPriorityAndDueDate() {
        List<ProjectTask> sorted = MergeSort.sort(
                createTasks(), TaskComparators.BY_PRIORITY_THEN_DUE_DATE);

        assertEquals(3, sorted.get(0).getPriority());
        assertEquals(2, sorted.get(1).getPriority());
        assertEquals(1, sorted.get(2).getPriority());
    }

    @Test
    void doesNotChangeOriginalList() {
        List<ProjectTask> tasks = createTasks();

        MergeSort.sort(tasks, TaskComparators.BY_ASSIGNMENT_ID);

        assertEquals("A103", tasks.get(0).getAssignmentId());
    }

    @Test
    void handlesEmptyList() {
        List<ProjectTask> sorted = MergeSort.sort(
                new ArrayList<>(), TaskComparators.BY_ASSIGNMENT_ID);

        assertTrue(sorted.isEmpty());
    }

    @Test
    void handlesSingleTask() {
        List<ProjectTask> tasks = new ArrayList<>();
        tasks.add(new ProjectTask("A101", "Math Homework", "MTH 264", "2026-11-01", 1, false));

        List<ProjectTask> sorted = MergeSort.sort(
                tasks, TaskComparators.BY_ASSIGNMENT_ID);

        assertEquals(1, sorted.size());
        assertEquals("A101", sorted.get(0).getAssignmentId());
    }
}