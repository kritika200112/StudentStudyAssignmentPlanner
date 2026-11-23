import java.util.Comparator;

public class TaskComparators {

    public static final Comparator<ProjectTask> BY_ASSIGNMENT_ID =
            Comparator.comparing(ProjectTask::getAssignmentId);

    public static final Comparator<ProjectTask> BY_PRIORITY_THEN_DUE_DATE =
            Comparator.comparingInt(ProjectTask::getPriority)
                    .reversed()
                    .thenComparing(ProjectTask::getDueDate)
                    .thenComparing(ProjectTask::getAssignmentId);
}