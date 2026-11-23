import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SequenceSearchTest {

    @Test
    void findExistingAssignment() {
        List<ProjectTask> tasks = new ArrayList<>();

        tasks.add(new ProjectTask(
                "A101", "Math Homework", "MTH 264",
                "2026-10-05", 1, false));

        tasks.add(new ProjectTask(
                "A102", "Java Project", "CSC 223",
                "2026-10-10", 2, false));

        ProjectTask result =
                SequenceSearch.findByAssignmentId(tasks, "A102");

        assertNotNull(result);
        assertEquals("A102", result.getAssignmentId());
    }

    @Test
    void findFirstAssignment() {
        List<ProjectTask> tasks = new ArrayList<>();

        tasks.add(new ProjectTask(
                "A101", "Math Homework", "MTH 264",
                "2026-10-05", 1, false));

        ProjectTask result =
                SequenceSearch.findByAssignmentId(tasks, "A101");

        assertNotNull(result);
        assertEquals("A101", result.getAssignmentId());
    }

    @Test
    void returnNullWhenAssignmentDoesNotExist() {
        List<ProjectTask> tasks = new ArrayList<>();

        tasks.add(new ProjectTask(
                "A101", "Math Homework", "MTH 264",
                "2026-10-05", 1, false));

        assertNull(
                SequenceSearch.findByAssignmentId(tasks, "A999"));
    }

    @Test
    void returnNullForEmptyList() {
        List<ProjectTask> tasks = new ArrayList<>();

        assertNull(
                SequenceSearch.findByAssignmentId(tasks, "A101"));
    }

    @Test
    void rejectNullList() {
        assertThrows(
                IllegalArgumentException.class,
                () -> SequenceSearch.findByAssignmentId(null, "A101"));
    }

    @Test
    void rejectNullAssignmentId() {
        List<ProjectTask> tasks = new ArrayList<>();

        assertThrows(
                IllegalArgumentException.class,
                () -> SequenceSearch.findByAssignmentId(tasks, null));
    }

    @Test
    void rejectBlankAssignmentId() {
        List<ProjectTask> tasks = new ArrayList<>();

        assertThrows(
                IllegalArgumentException.class,
                () -> SequenceSearch.findByAssignmentId(tasks, " "));
    }
}