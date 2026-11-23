
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class PerformanceExperiment {

    private static final int[] SIZES = {100, 500, 1000, 2000, 5000};
    private static final int TRIALS = 3;

    public static void main(String[] args) throws IOException {

        Random random = new Random(42);

        try (FileWriter sortWriter =
                     new FileWriter("performance_results.csv");
             FileWriter searchWriter =
                     new FileWriter("search_results.csv")) {

            sortWriter.write(
                    "algorithm,inputSize,distribution,trial,comparisons,swaps,shifts,copies,maximumDepth,elapsedNanoseconds\n");

            searchWriter.write(
                    "algorithm,inputSize,target,trial,elapsedNanoseconds\n");

            for (int size : SIZES) {

                for (int trial = 1; trial <= TRIALS; trial++) {

                    List<ProjectTask> tasks = createTasks(size);
                    Collections.shuffle(tasks, random);

                    // Insertion Sort
                    long start = System.nanoTime();

                    InsertionSort.sort(
                            tasks,
                            TaskComparators.BY_PRIORITY_THEN_DUE_DATE);

                    long insertionTime = System.nanoTime() - start;

                    long insertionComparisons = InsertionSort.comparisons;
                    long insertionShifts = InsertionSort.shifts;
                    long insertionCopies = InsertionSort.copies;

                    sortWriter.write(
                            "InsertionSort," + size + ",RANDOM," + trial + ","
                                    + insertionComparisons + ",0,"
                                    + insertionShifts + ","
                                    + insertionCopies + ",0,"
                                    + insertionTime + "\n");

                    // Merge Sort
                    start = System.nanoTime();

                    MergeSort.sort(
                            tasks,
                            TaskComparators.BY_PRIORITY_THEN_DUE_DATE);

                    long mergeTime = System.nanoTime() - start;

                    long mergeComparisons = MergeSort.comparisons;
                    long mergeCopies = MergeSort.copies;
                    int mergeDepth = MergeSort.maximumDepth;

                    sortWriter.write(
                            "MergeSort," + size + ",RANDOM," + trial + ","
                                    + mergeComparisons + ",0,0,"
                                    + mergeCopies + ","
                                    + mergeDepth + ","
                                    + mergeTime + "\n");

                    // Prepare ID-sorted list for searching
                    List<ProjectTask> idSortedTasks =
                            new ArrayList<>(tasks);

                    idSortedTasks.sort(
                            TaskComparators.BY_ASSIGNMENT_ID);

                    String targetId = String.format("A%06d", size);

                    // Sequential Search
                    start = System.nanoTime();

                    SequenceSearch.findByAssignmentId(
                            idSortedTasks, targetId);

                    long sequentialTime = System.nanoTime() - start;

                    searchWriter.write(
                            "SequentialSearch," + size + ",LAST_ITEM,"
                                    + trial + "," + sequentialTime + "\n");

                    // Binary Search
                    start = System.nanoTime();

                    BinarySearch.findByAssignmentId(
                            idSortedTasks, targetId);

                    long binaryTime = System.nanoTime() - start;

                    searchWriter.write(
                            "BinarySearch," + size + ",LAST_ITEM,"
                                    + trial + "," + binaryTime + "\n");

                    // Display all measurements
                    System.out.println(
                            "Size: " + size + " | Trial: " + trial
                                    + "\nInsertion Sort: time=" + insertionTime
                                    + " ns, comparisons=" + insertionComparisons
                                    + ", shifts=" + insertionShifts
                                    + ", copies=" + insertionCopies
                                    + "\nMerge Sort: time=" + mergeTime
                                    + " ns, comparisons=" + mergeComparisons
                                    + ", copies=" + mergeCopies
                                    + ", maximum depth=" + mergeDepth
                                    + "\nSequential Search: " + sequentialTime
                                    + " ns | Binary Search: " + binaryTime
                                    + " ns\n"
                    );
                }
            }
        }

        System.out.println("Performance experiments completed!");
        System.out.println("Sort results saved to performance_results.csv");
        System.out.println("Search results saved to search_results.csv");
    }

    private static List<ProjectTask> createTasks(int size) {

        List<ProjectTask> tasks = new ArrayList<>();

        for (int i = 1; i <= size; i++) {

            String id = String.format("A%06d", i);
            int priority = (i % 3) + 1;

            String dueDate = String.format(
                    "2026-%02d-%02d",
                    (i % 12) + 1,
                    (i % 28) + 1);

            tasks.add(new ProjectTask(
                    id,
                    "Assignment " + i,
                    "CSC 223",
                    dueDate,
                    priority,
                    false
            ));
        }

        return tasks;
    }
}

