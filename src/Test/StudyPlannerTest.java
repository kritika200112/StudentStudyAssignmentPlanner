import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StudyPlannerTest {

    private ProjectTask makeTask(String id, String title) {
        return new ProjectTask(
                id, title, "CSC 223", "2026-10-25", 1, false);
    }

    @Test
    void addsTaskAndCountsTasks() {
        StudyPlanner planner = new StudyPlanner();
        planner.addTask(makeTask("A101", "Java"));
        assertEquals(1, planner.getTaskCount());
    }

    @Test
    void retrievesTaskById() {
        StudyPlanner planner = new StudyPlanner();
        planner.addTask(makeTask("A101", "Java"));
        assertEquals("Java", planner.getTask("A101").getTitle());
    }

    @Test
    void rejectsNullTask() {
        StudyPlanner planner = new StudyPlanner();
        assertThrows(IllegalArgumentException.class,
                () -> planner.addTask(null));
    }

    @Test
    void rejectsDuplicateTaskId() {
        StudyPlanner planner = new StudyPlanner();
        planner.addTask(makeTask("A101", "Java"));
        assertThrows(IllegalArgumentException.class,
                () -> planner.addTask(makeTask("A101", "Calculus")));
    }

    @Test
    void rejectsMissingTask() {
        StudyPlanner planner = new StudyPlanner();
        assertThrows(IllegalArgumentException.class,
                () -> planner.getTask("A999"));
    }

    @Test
    void updatesTask() {
        StudyPlanner planner = new StudyPlanner();
        planner.addTask(makeTask("A101", "Java"));

        planner.updateTask("A101", "Updated Java", "CSC 223",
                "2026-10-26", 2);

        assertEquals("Updated Java", planner.getTask("A101").getTitle());
    }

    @Test
    void removesTask() {
        StudyPlanner planner = new StudyPlanner();
        planner.addTask(makeTask("A101", "Java"));
        assertTrue(planner.removeTask("A101"));
        assertEquals(0, planner.getTaskCount());
    }

    @Test
    void returnsFalseWhenRemovingMissingTask() {
        StudyPlanner planner = new StudyPlanner();
        assertFalse(planner.removeTask("A999"));
    }

    @Test
    void preservesOrderAfterRemoval() {
        StudyPlanner planner = new StudyPlanner();
        planner.addTask(makeTask("A101", "Java"));
        planner.addTask(makeTask("A102", "Calculus"));
        planner.removeTask("A101");

        assertEquals("A102",
                planner.getAllTasks().get(0).getAssignmentId());
    }

    @Test
    void countsCompletedAndIncompleteTasks() {
        StudyPlanner planner = new StudyPlanner();
        planner.addTask(makeTask("A101", "Java"));
        planner.addTask(new ProjectTask(
                "A102", "Geology", "GOL 105",
                "2026-10-26", 2, true));

        assertEquals(1, planner.getCompletedTaskCount());
        assertEquals(1, planner.getIncompleteTaskCount());
    }

    @Test
    void startsEmpty() {
        StudyPlanner planner = new StudyPlanner();
        assertEquals(0, planner.getTaskCount());
        assertTrue(planner.getAllTasks().isEmpty());
    }
}
