Student Study Assignment Planner

Final Project Report and Software Submission

Course: CSC 223 – Data Structures and Algorithms
Project: Student Study Assignment Planner
Project Stage: Final Software Release
Version: 1.0.0 (proposed release identifier)
Date: December 12, 2026

⸻

Part 1: Executive Summary and Project Context

1.1 Project Overview

The Student Study Assignment Planner is a Java-based application designed to help students organize academic assignments, manage deadlines, prioritize tasks, and understand relationships between assignments.

Students often manage multiple courses and assignments with different due dates, priorities, and completion statuses. Without an organized system, it can become difficult to determine which assignments require attention and which tasks should be completed first.

This project addresses that problem by combining object-oriented programming with data structures and algorithms to manage assignment information and support academic task organization.

1.2 Intended Users

The primary intended users are students who need to organize assignments across multiple courses. The application is designed to demonstrate how software can support assignment tracking, task processing, searching, sorting, and dependency management.

1.3 Primary Goals

The main goals are:

* Organize student assignment records.
* Track assignment details, deadlines, priorities, and completion status.
* Support efficient task searching and sorting.
* Process assignments using appropriate data structures.
* Represent assignment dependencies using a directed weighted graph.
* Apply graph traversal algorithms to explore assignment relationships.
* Maintain consistency between assignment records and supporting data structures.
* Verify application behavior through automated testing.

1.4 Major Features

The project includes assignment management, task processing, searching, sorting, priority handling, and assignment dependency management.

The application uses Java classes to separate assignment information, planning operations, processing logic, and data-structure implementations.

1.5 Final Project Status

The project has progressed through multiple development milestones. The final release documentation consolidates the application architecture, data structures, algorithms, testing evidence, performance investigations, and known limitations.

The previously reported automated test result was 76 passing tests. Final release verification must confirm that the complete test suite still passes against the exact submitted version.

2. Requirements and Project Scope

2.1 Project Scope

The Student Study Assignment Planner is a Java application designed to help students organize assignments, track completion, and manage study priorities. The project uses object-oriented programming and multiple data structures and algorithms to support assignment management and processing.

The application focuses on organizing academic tasks and representing relationships between assignments through a dependency graph.

2.2 Functional Requirements

The main functional requirements include:

1. Create and manage student assignment records.
2. Add, retrieve, update, and remove assignments.
3. Track assignment completion status.
4. Organize pending assignments using a task-processing queue.
5. Represent assignment dependencies using a directed, weighted graph.
6. Search for assignments using search algorithms.
7. Sort assignments using sorting algorithms.
8. Traverse assignment dependencies and find paths between assignments.

2.3 Quality Requirements

The project also considers the following quality requirements:

* Reliability: The application should handle invalid input and prevent duplicate assignment identifiers.
* Maintainability: Classes should have clearly defined responsibilities.
* Efficiency: Appropriate data structures and algorithms should be used for common operations.
* Usability: Assignment information should be organized in a clear and understandable way.
* Data consistency: Assignment records and their dependency relationships should remain synchronized when assignments are added or removed.

2.4 Requirements Traceability

Requirement	Implementation	Verification
Manage assignments	StudyPlanner	Assignment management tests
Store assignment information	ProjectTask	Assignment model tests
Process pending tasks	TaskProcessingQueue	Queue tests
Represent dependencies	AssignmentGraph	Graph tests
Traverse dependencies	GraphTraversal	Traversal tests
Search for assignments	Search algorithm classes	Search tests
Sort assignments	Sorting algorithm classes	Sorting tests

The implementation and testing sections later in this report provide further details about how these requirements were addressed.

3. Architecture and Object-Oriented Design

3.1 Application Architecture

The Student Study Assignment Planner follows an object-oriented design in which responsibilities are divided among separate Java classes. Each class handles a specific part of the application, making the system easier to understand, test, and maintain.

The main application coordinates the user-facing functionality, while supporting classes manage assignment records, task processing, searching, sorting, and assignment dependencies.

3.2 Main Components

The major components include:

* StudentStudyAssignmentPlanner: Provides the main application entry point.
* Student: Represents student information.
* ProjectTask: Represents an individual academic assignment.
* StudyPlanner: Manages assignment records and coordinates assignment operations.
* TaskProcessingQueue: Organizes pending tasks using a first-in, first-out approach.
* AssignmentGraph: Represents relationships between assignments using a directed, weighted adjacency list.
* GraphTraversal: Provides breadth-first search, depth-first search, reachability, and path-finding operations.
* Search and sorting classes: Provide algorithms for locating and ordering assignment information.

3.3 Data Ownership and Integration

The StudyPlanner class acts as the main manager of assignment records. Each assignment is identified by a unique assignment ID.

The AssignmentGraph stores assignment IDs as graph vertices rather than maintaining duplicate assignment objects. This design separates assignment information from dependency relationships.

When an assignment is added or removed through StudyPlanner, the corresponding graph vertex is also added or removed. This integration helps maintain consistency between assignment records and graph relationships.

3.4 Object-Oriented Design Principles

The application uses several object-oriented design principles:

* Encapsulation: Classes manage their own data and provide methods for accessing or modifying it.
* Abstraction: Complex operations are provided through methods so that other classes do not need to understand every implementation detail.
* Modularity: Responsibilities are divided among separate classes.
* Separation of concerns: Assignment management, task processing, searching, sorting, and graph traversal are handled by different components.

This architecture makes the application easier to extend and maintain.

4. Data Structures and Algorithms

4.1 Data Structures Used

The Student Study Assignment Planner uses multiple data structures to organize and process assignment information.

Data Structure	Application	Purpose
ArrayList	StudyPlanner	Stores assignment records
ArrayDeque	TaskProcessingQueue	Processes pending tasks in FIFO order
LinkedHashMap	AssignmentGraph	Stores graph vertices and adjacency relationships
HashSet	GraphTraversal	Tracks visited vertices during traversal
LinkedHashMap	GraphTraversal	Tracks predecessor relationships when reconstructing paths

4.2 Assignment Dependency Graph

The AssignmentGraph class uses a directed, weighted adjacency-list representation.

Each vertex represents an assignment ID. Each directed edge represents a dependency relationship, and its weight represents estimated study hours.

The graph supports operations such as:

* Adding and removing vertices.
* Adding and removing directed edges.
* Checking whether vertices and edges exist.
* Retrieving neighboring assignments.
* Retrieving edge weights.
* Counting vertices and edges.
* Checking the graph’s structural validity.

The implementation rejects invalid edge weights, missing vertices, and self-loops. Duplicate edges are not added.

4.3 Graph Traversal Algorithms

The GraphTraversal class implements the following algorithms:

Breadth-First Search (BFS): Uses a queue to visit vertices level by level. It is also used for reachability checks and finding a path with the fewest edges.

Depth-First Search (DFS): Uses recursion and the call stack to explore a path as deeply as possible before backtracking.

Path Finding: Uses BFS and predecessor information to reconstruct a path between two assignments. The returned path minimizes the number of edges, not the total edge weight.

For an adjacency-list graph, BFS and DFS have a time complexity of O(V + E), where V represents vertices and E represents edges.

4.4 Searching and Sorting Algorithms

The project includes sequential search and binary search for locating assignment information.

It also includes insertion sort and merge sort for organizing assignment information. TaskComparators provides comparison logic for sorting tasks according to selected attributes.

Sequential search examines items one at a time. Binary search repeatedly divides a sorted search range, making it more efficient for larger sorted collections.

Insertion sort is useful for smaller collections, while merge sort provides more efficient scaling for larger collections.

4.5 Data Structure and Algorithm Selection

The structures and algorithms were selected according to the operations required by the application.

ArrayList provides convenient storage and iteration for assignment records. ArrayDeque supports efficient FIFO queue operations. An adjacency list avoids storing unnecessary connections between unrelated assignments. BFS and DFS provide ways to explore dependency relationships.

These choices demonstrate how selecting suitable data structures and algorithms can improve organization, functionality, and performance.

5. Complexity and Performance Analysis

5.1 Theoretical Complexity

The application uses algorithms with different time complexities depending on their operations.

Algorithm or Operation	Time Complexity
Sequential Search	O(n)
Binary Search	O(log n)
Insertion Sort	O(n²) worst case
Merge Sort	O(n log n)
BFS	O(V + E)
DFS	O(V + E)
ArrayList access by index	O(1)
ArrayList search by value	O(n)
Hash-based lookup	O(1) average case

The graph traversal algorithms depend on both the number of vertices and the number of edges. This is why graph density affects measured performance.

5.2 Experimental Method

Performance experiments were conducted using different input sizes to compare algorithm behavior.

The graph experiments measured BFS and DFS on sparse and dense graphs with 100, 250, 500, 750, and 1,000 vertices. Three trials were recorded for each configuration, and average execution times were calculated.

The search experiments compared sequential search and binary search using input sizes of 100, 500, 1,000, 2,000, and 5,000 items. The target was the last item in the search collection.

Execution times were recorded in nanoseconds and saved in CSV files for analysis.

5.3 Search Performance Results

The measured average search times were:

Input Size	Sequential Search (ns)	Binary Search (ns)
100	55,263	50,681
500	33,667	1,361
1,000	84,306	1,473
2,000	114,139	1,584
5,000	322,417	2,930

The results generally show that binary search performs better than sequential search as the input size increases. This supports the theoretical difference between O(n) and O(log n) search complexity.

The measurements also show variation between trials. Runtime measurements can be affected by JVM warm-up, garbage collection, and other system activity, so small differences should not be treated as exact performance guarantees.

5.4 Graph Performance Results

The graph experiments compared BFS and DFS using sparse and dense graph structures.

The sparse graph measurements showed variation between trials and did not increase perfectly with every input size. This is expected in short runtime experiments because of system and JVM overhead.

The dense graph measurements generally showed higher traversal times as the number of edges increased. This supports the O(V + E) theoretical complexity of graph traversal: both vertices and edges affect the amount of work.

The project includes two graph performance visualizations:

* sparse_graph_performance.png
* dense_graph_performance.png

The raw graph measurements are stored in graph_performance_results.csv.

5.5 Performance Analysis and Optimization Decisions

The experiments demonstrate that algorithm selection matters as input sizes grow.

Binary search is a suitable choice when the search collection is sorted and efficient lookup is important. Merge sort provides better theoretical scaling than insertion sort for larger collections.

For dependency traversal, the adjacency-list representation is appropriate because it stores only existing edges rather than every possible connection. BFS and DFS can then examine the graph in O(V + E) time.

The measurements should be interpreted alongside theoretical complexity because individual execution times can vary between trials and environments.

5.6 Performance Limitations

The experiments were conducted using a limited number of trials and input sizes. The measurements represent the tested environment and should not be considered universal benchmarks.

Additional experiments with more trials, larger datasets, and controlled JVM warm-up would provide stronger performance comparisons.

6. Testing and Quality Assurance

6.1 Testing Approach

Testing was used throughout development to verify that individual classes and application components behaved as expected.

The project uses JUnit tests to check assignment management, queue operations, graph functionality, searching, sorting, and other implemented features.

6.2 Test Results

The latest reported test run completed with:

* Total tests passed: 76
* Failed tests: 0

These results indicate that the tested functionality passed the project’s test suite at that stage of development.

6.3 Representative Test Coverage

The test suite covers important application behaviors, including:

* Creating, retrieving, updating, and removing assignments.
* Rejecting invalid or duplicate assignment identifiers.
* Adding and processing queued tasks in FIFO order.
* Preventing completed or duplicate tasks from being added to the queue.
* Adding and removing graph vertices and edges.
* Rejecting invalid graph relationships and edge weights.
* Checking graph reachability and finding paths.
* Verifying search and sorting behavior.

6.4 Defect Handling and Reliability

During development, issues were investigated and corrected through code review and testing. Examples of important validation checks include preventing duplicate assignment IDs, rejecting invalid graph edges, and ensuring that removing an assignment also removes its graph relationships.

These checks help reduce invalid application states and improve reliability.

6.5 Security and Privacy Considerations

The application is designed as a local academic assignment planner. It does not require students to enter sensitive personal information to manage assignment records.

Input validation is used to reject invalid identifiers and invalid graph relationships. The application should still be tested further before being used to store sensitive student information or deployed in a production environment.

6.6 Testing Limitations

The reported test results reflect the test suite available during development. They do not prove that every possible input or real-world situation has been tested.

Further testing could include larger datasets, additional invalid-input cases, and more extensive integration testing.

7. Software Release and Repository

7.1 Software Release

The Student Study Assignment Planner is being prepared as a final academic software release. The release includes the Java application, supporting data structures and algorithms, automated tests, performance measurements, and technical documentation.

The project is maintained as a Maven-based Java application.

7.2 Repository Organization

The project repository contains the application source code, test classes, project configuration, and supporting documentation.

Important documentation and evidence files include:

* README.md
* graph_design.md
* graph_diagram.md
* graph_integration.md
* graph_milestone_9_report.md
* graph_performance.md
* graph_performance_results.csv
* search_results.csv
* sparse_graph_performance.png
* dense_graph_performance.png

These files provide information about the system design, graph integration, algorithm performance, and testing evidence.

7.3 Version and Release Identification

The final release version, repository URL, commit identifier, and release tag must be recorded from the actual Git repository before submission.

* Repository URL: To be verified.
* Release version: To be assigned or verified.
* Git tag: To be created or verified.
* Commit identifier: To be recorded.
* Release date: December 2026.

7.4 Build and Verification

The project uses Maven for build configuration and dependency management.

Before submission, the final project should be built and tested from a clean checkout to verify that the required files and dependencies are available and that the application can be run successfully.

The final submission should include evidence of the successful build and test execution.

7.5 Development History

The project was developed incrementally. Earlier milestones focused on individual application features and data structures. Later work integrated these components into the Student Study Assignment Planner and added graph functionality, performance analysis, testing, and documentation.

This progressive development approach helped improve the organization and integration of the application.

8. Project Evaluation and Future Improvements

8.1 Overall Evaluation

The Student Study Assignment Planner demonstrates how object-oriented programming, data structures, and algorithms can be combined to build a practical academic planning application.

The project includes assignment management, task processing, searching, sorting, and dependency graph functionality. Automated testing and performance experiments were also used to evaluate the implementation.

The development process provided experience in designing separate components and integrating them into a larger Java application.

8.2 Current Limitations

Some limitations remain:

* The application could benefit from a more advanced graphical user interface.
* Performance experiments were conducted with a limited number of trials and input sizes.
* The dependency graph finds paths based on the number of edges rather than the total estimated study hours.
* Additional validation and integration testing could improve confidence in unusual situations.
* Persistent storage could be added so assignment information remains available after the application closes.

8.3 Future Improvements

Possible future improvements include:

1. Adding a graphical user interface for easier assignment management.
2. Adding database or file-based storage.
3. Implementing weighted shortest-path algorithms for dependency planning.
4. Adding reminders and deadline notifications.
5. Improving performance experiments with larger datasets and more trials.
6. Expanding automated tests and integration testing.

8.4 Lessons Learned

This project strengthened my understanding of object-oriented design, data structure selection, algorithm implementation, testing, and software integration.

I learned that choosing the right data structure depends on the operations an application needs to perform. I also learned that theoretical complexity and measured performance should be considered together when evaluating an algorithm.

9. AI Use Disclosure

ChatGPT was used as a supporting tool during development to help clarify project requirements, explain programming concepts, organize technical documentation, and review written explanations.

The application code, implementation decisions, testing, and final project review were completed as part of my coursework. AI assistance was used as a learning and documentation aid, and the submitted work was reviewed by me.