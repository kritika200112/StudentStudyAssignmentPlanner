import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InsertionSortTest {

    @Test
    void sortsTasksByAssignmentId() {
        List<ProjectTask> tasks = new ArrayList<>();

        tasks.add(new ProjectTask("A103", "Geology", "GOL 105", "2026-11-03", 3, false));
        tasks.add(new ProjectTask("A101", "Math", "MTH 264", "2026-11-01", 1, false));
        tasks.add(new ProjectTask("A102", "Java", "CSC 223", "2026-11-02", 2, false));

        List<ProjectTask> sorted =
                InsertionSort.sort(tasks, TaskComparators.BY_ASSIGNMENT_ID);

        assertEquals("A101", sorted.get(0).getAssignmentId());
        assertEquals("A102", sorted.get(1).getAssignmentId());
        assertEquals("A103", sorted.get(2).getAssignmentId());
    }

    @Test
    void handlesEmptyList() {
        List<ProjectTask> sorted = InsertionSort.sort(
                new ArrayList<>(), TaskComparators.BY_ASSIGNMENT_ID);

        assertTrue(sorted.isEmpty());
    }

    @Test
    void doesNotChangeOriginalList() {
        List<ProjectTask> tasks = new ArrayList<>();
        tasks.add(new ProjectTask("A103", "Geology", "GOL 105", "2026-11-03", 3, false));
        tasks.add(new ProjectTask("A101", "Math", "MTH 264", "2026-11-01", 1, false));

        InsertionSort.sort(tasks, TaskComparators.BY_ASSIGNMENT_ID);

        assertEquals("A103", tasks.get(0).getAssignmentId());
    }

    @Test
    void rejectsNullList() {
        assertThrows(IllegalArgumentException.class,
                () -> InsertionSort.sort(null, TaskComparators.BY_ASSIGNMENT_ID));
    }

    @Test
    void rejectsNullComparator() {
        assertThrows(IllegalArgumentException.class,
                () -> InsertionSort.sort(new ArrayList<>(), null));
    }
}