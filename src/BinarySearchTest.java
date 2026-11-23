import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BinarySearchTest {

    private List<ProjectTask> createSortedTasks() {
        List<ProjectTask> tasks = new ArrayList<>();

        tasks.add(new ProjectTask("A101", "Math Homework", "MTH 264", "2026-11-01", 1, false));
        tasks.add(new ProjectTask("A102", "Java Project", "CSC 223", "2026-11-02", 2, false));
        tasks.add(new ProjectTask("A103", "Geology Lab", "GOL 105", "2026-11-03", 3, false));

        return tasks;
    }

    @Test
    void findsExistingAssignment() {
        List<ProjectTask> tasks = createSortedTasks();

        ProjectTask result = BinarySearch.findByAssignmentId(tasks, "A102");

        assertNotNull(result);
        assertEquals("A102", result.getAssignmentId());
    }

    @Test
    void findsFirstAssignment() {
        List<ProjectTask> tasks = createSortedTasks();

        ProjectTask result = BinarySearch.findByAssignmentId(tasks, "A101");

        assertNotNull(result);
        assertEquals("A101", result.getAssignmentId());
    }

    @Test
    void findsLastAssignment() {
        List<ProjectTask> tasks = createSortedTasks();

        ProjectTask result = BinarySearch.findByAssignmentId(tasks, "A103");

        assertNotNull(result);
        assertEquals("A103", result.getAssignmentId());
    }

    @Test
    void returnsNullWhenAssignmentDoesNotExist() {
        List<ProjectTask> tasks = createSortedTasks();

        assertNull(BinarySearch.findByAssignmentId(tasks, "A999"));
    }

    @Test
    void returnsNullForEmptyList() {
        assertNull(BinarySearch.findByAssignmentId(new ArrayList<>(), "A101"));
    }

    @Test
    void throwsExceptionForNullList() {
        assertThrows(IllegalArgumentException.class,
                () -> BinarySearch.findByAssignmentId(null, "A101"));
    }

    @Test
    void throwsExceptionForBlankAssignmentId() {
        List<ProjectTask> tasks = createSortedTasks();

        assertThrows(IllegalArgumentException.class,
                () -> BinarySearch.findByAssignmentId(tasks, " "));
    }
}