import java.util.ArrayList;
import java.util.List;

public class StudyPlanner {

    private final List<ProjectTask> tasks;
    private final AssignmentGraph dependencyGraph;

    public StudyPlanner() {
        tasks = new ArrayList<>();
        dependencyGraph = new AssignmentGraph();
    }

    public void addTask(ProjectTask task) {
        if (task == null) {
            throw new IllegalArgumentException(
                    "Task cannot be null.");
        }

        if (findTaskById(task.getAssignmentId()) != null) {
            throw new IllegalArgumentException(
                    "An assignment with this ID already exists.");
        }

        tasks.add(task);
        dependencyGraph.addVertex(task.getAssignmentId());
    }

    public ProjectTask getTask(String assignmentId) {
        validateId(assignmentId);

        ProjectTask task = findTaskById(assignmentId);

        if (task == null) {
            throw new IllegalArgumentException(
                    "Assignment not found: " + assignmentId);
        }

        return task;
    }

    public boolean updateTask(String assignmentId, String newTitle,
                              String newCourse, String newDueDate,
                              int newPriority) {

        ProjectTask task = getTask(assignmentId);

        task.setTitle(newTitle);
        task.setCourse(newCourse);
        task.setDueDate(newDueDate);
        task.setPriority(newPriority);

        return true;
    }

    public boolean removeTask(String assignmentId) {
        validateId(assignmentId);

        ProjectTask task = findTaskById(assignmentId);

        if (task == null) {
            return false;
        }

        tasks.remove(task);
        dependencyGraph.removeVertex(assignmentId);

        return true;
    }

    public List<ProjectTask> getAllTasks() {
        return new ArrayList<>(tasks);
    }

    public int getTaskCount() {
        return tasks.size();
    }

    public int getCompletedTaskCount() {
        int count = 0;

        for (ProjectTask task : tasks) {
            if (task.isCompleted()) {
                count++;
            }
        }

        return count;
    }

    public int getIncompleteTaskCount() {
        return getTaskCount() - getCompletedTaskCount();
    }

    // Add a directed dependency between two assignments.
    // The first assignment must be completed before the second.
    public boolean addDependency(
            String prerequisiteId,
            String dependentId,
            double estimatedStudyHours) {

        getTask(prerequisiteId);
        getTask(dependentId);

        return dependencyGraph.addEdge(
                prerequisiteId,
                dependentId,
                estimatedStudyHours);
    }

    // Remove an assignment dependency.
    public boolean removeDependency(
            String prerequisiteId,
            String dependentId) {

        return dependencyGraph.removeEdge(
                prerequisiteId, dependentId);
    }

    // Access the assignment dependency graph.
    public AssignmentGraph getDependencyGraph() {
        return dependencyGraph;
    }

    // Find assignments that depend directly on another assignment.
    public List<String> getDependentAssignments(String assignmentId) {
        return dependencyGraph.getNeighbors(assignmentId);
    }

    // Find a dependency path between two assignments.
    public List<String> findDependencyPath(
            String startId, String destinationId) {

        return GraphTraversal.findPath(
                dependencyGraph, startId, destinationId);
    }

    private ProjectTask findTaskById(String assignmentId) {
        for (ProjectTask task : tasks) {
            if (task.getAssignmentId().equals(assignmentId)) {
                return task;
            }
        }

        return null;
    }

    private void validateId(String assignmentId) {
        if (assignmentId == null || assignmentId.isBlank()) {
            throw new IllegalArgumentException(
                    "Assignment ID cannot be empty.");
        }
    }
}
