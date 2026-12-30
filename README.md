# Data Structures and Algorithms (Java)

A comprehensive collection of **75 standalone Java implementations** organized into **19 topic folders**, covering both **Data Structures & Algorithms (DSA)** and **Design & Analysis of Algorithms (DAA)** syllabi.

Every file is self-contained (no `package` declarations or external dependencies), so each program can be compiled and run independently.

## Quick Start

**Requirements:** Java 17 or higher *(verified with JDK 26 and `javac -Xlint:all`)*

```bash
cd Graphs
javac Dijkstra.java
java Dijkstra
```

Or run directly without creating a `.class` file (Java 11+):

```bash
java Graphs/Dijkstra.java
```

> **VS Code / Antigravity IDE:** `.vscode/settings.json` configures all 19 topic folders under `java.project.sourcePaths` so every file works cleanly with zero package errors. If stale errors appear after pulling or moving folders, run **`Java: Clean Java Language Server Workspace`**.

## Repository Contents

### Data Structures

| Folder | Files |
| --- | --- |
| [`LinkedList/`](LinkedList/) (7) | [`SinglyLinkedList.java`](LinkedList/SinglyLinkedList.java), [`DoublyLinkedList.java`](LinkedList/DoublyLinkedList.java), [`CircularLinkedList.java`](LinkedList/CircularLinkedList.java), [`StackUsingLinkedList.java`](LinkedList/StackUsingLinkedList.java), [`QueueUsingLinkedList.java`](LinkedList/QueueUsingLinkedList.java), [`PolynomialAdditionUsingLinkedList.java`](LinkedList/PolynomialAdditionUsingLinkedList.java), [`PolynomialMultiplicationUsingLinkedList.java`](LinkedList/PolynomialMultiplicationUsingLinkedList.java) |
| [`Stack/`](Stack/) (3) | [`Stack.java`](Stack/Stack.java), [`ExpressionEvaluation.java`](Stack/ExpressionEvaluation.java), [`InfixConversion.java`](Stack/InfixConversion.java) |
| [`Queue/`](Queue/) (4) | [`Queue.java`](Queue/Queue.java), [`LinearQueue.java`](Queue/LinearQueue.java), [`CircularQueue.java`](Queue/CircularQueue.java), [`Deque.java`](Queue/Deque.java) |
| [`Trees/`](Trees/) (4) | [`BinaryTree.java`](Trees/BinaryTree.java), [`ExpressionTree.java`](Trees/ExpressionTree.java), [`BST.java`](Trees/BST.java), [`AVLTree.java`](Trees/AVLTree.java) |
| [`Heaps/`](Heaps/) (3) | [`BinaryHeap.java`](Heaps/BinaryHeap.java), [`HeapSort.java`](Heaps/HeapSort.java), [`PriorityQueueUsingHeap.java`](Heaps/PriorityQueueUsingHeap.java) |
| [`Hashing/`](Hashing/) (5) | [`HashFunctions.java`](Hashing/HashFunctions.java), [`SeparateChainingHashTable.java`](Hashing/SeparateChainingHashTable.java), [`OpenAddressingHashTable.java`](Hashing/OpenAddressingHashTable.java), [`RehashingHashTable.java`](Hashing/RehashingHashTable.java), [`ExtendibleHashing.java`](Hashing/ExtendibleHashing.java) |

### Algorithms & Design Paradigms

| Folder | Files |
| --- | --- |
| [`Searching/`](Searching/) (2) | [`LinearSearch.java`](Searching/LinearSearch.java), [`BinarySearch.java`](Searching/BinarySearch.java) |
| [`Sorting/`](Sorting/) (6) | [`BubbleSort.java`](Sorting/BubbleSort.java), [`InsertionSort.java`](Sorting/InsertionSort.java), [`SelectionSort.java`](Sorting/SelectionSort.java), [`CountingSort.java`](Sorting/CountingSort.java), [`MergeSort.java`](Sorting/MergeSort.java), [`QuickSort.java`](Sorting/QuickSort.java) |
| [`Graphs/`](Graphs/) (12) | [`GraphRepresentation.java`](Graphs/GraphRepresentation.java), [`BFS.java`](Graphs/BFS.java), [`DFS.java`](Graphs/DFS.java), [`PrimsMST.java`](Graphs/PrimsMST.java), [`KruskalsMST.java`](Graphs/KruskalsMST.java), [`Dijkstra.java`](Graphs/Dijkstra.java), [`BellmanFord.java`](Graphs/BellmanFord.java), [`FloydWarshall.java`](Graphs/FloydWarshall.java), [`FordFulkerson.java`](Graphs/FordFulkerson.java), [`EdmondsKarp.java`](Graphs/EdmondsKarp.java), [`PushRelabel.java`](Graphs/PushRelabel.java), [`MaximumBipartiteMatching.java`](Graphs/MaximumBipartiteMatching.java) |
| [`Greedy/`](Greedy/) (2) | [`FractionalKnapsack.java`](Greedy/FractionalKnapsack.java), [`HuffmanEncoding.java`](Greedy/HuffmanEncoding.java) |
| [`DivideAndConquer/`](DivideAndConquer/) (2) | [`MaximumSubarrayProblem.java`](DivideAndConquer/MaximumSubarrayProblem.java), [`KaratsubaFasterIntegerMultiplicationAlgorithm.java`](DivideAndConquer/KaratsubaFasterIntegerMultiplicationAlgorithm.java) |
| [`DynamicProgramming/`](DynamicProgramming/) (5) | [`AssemblyLineScheduling.java`](DynamicProgramming/AssemblyLineScheduling.java), [`MatrixChainMultiplication.java`](DynamicProgramming/MatrixChainMultiplication.java), [`LongestCommonSubsequence.java`](DynamicProgramming/LongestCommonSubsequence.java), [`ZeroOneKnapsack.java`](DynamicProgramming/ZeroOneKnapsack.java), [`TravellingSalesmanDP.java`](DynamicProgramming/TravellingSalesmanDP.java) |
| [`Backtracking/`](Backtracking/) (3) | [`NQueens.java`](Backtracking/NQueens.java), [`SubsetSum.java`](Backtracking/SubsetSum.java), [`GraphColoring.java`](Backtracking/GraphColoring.java) |
| [`BranchAndBound/`](BranchAndBound/) (2) | [`JobSelectionBranchAndBound.java`](BranchAndBound/JobSelectionBranchAndBound.java), [`KnapsackBranchAndBound.java`](BranchAndBound/KnapsackBranchAndBound.java) |
| [`StringMatching/`](StringMatching/) (4) | [`NaiveStringMatching.java`](StringMatching/NaiveStringMatching.java), [`KMP.java`](StringMatching/KMP.java), [`RabinKarp.java`](StringMatching/RabinKarp.java), [`SuffixTree.java`](StringMatching/SuffixTree.java) |
| [`Geometric/`](Geometric/) (4) | [`LineSegmentIntersection.java`](Geometric/LineSegmentIntersection.java), [`SweepLineIntersection.java`](Geometric/SweepLineIntersection.java), [`GrahamsScan.java`](Geometric/GrahamsScan.java), [`JarvisMarch.java`](Geometric/JarvisMarch.java) |
| [`Randomized/`](Randomized/) (3) | [`RandomizedQuickSort.java`](Randomized/RandomizedQuickSort.java), [`HiringProblem.java`](Randomized/HiringProblem.java), [`KargersMinCut.java`](Randomized/KargersMinCut.java) |
| [`Approximation/`](Approximation/) (3) | [`VertexCoverApprox.java`](Approximation/VertexCoverApprox.java), [`SetCoverApprox.java`](Approximation/SetCoverApprox.java), [`TSPApproximation.java`](Approximation/TSPApproximation.java) |
| [`TowerOfHanoi/`](TowerOfHanoi/) (1) | [`TowerOfHanoi.java`](TowerOfHanoi/TowerOfHanoi.java) |

## Syllabus Coverage

- **DSA:** Linear Data Structures, Searching & Sorting, Trees & BST Operations (`min`, `max`, `k`-th minimum), Graphs (BFS, DFS, Prim's, Kruskal's, Dijkstra's), Hashing (division, multiplication, mid-square, folding, separate chaining, linear/quadratic/double/random probing, rehashing, extendible hashing), Heaps & AVL Trees.
- **DAA:** Greedy & Divide and Conquer, Dynamic Programming, Backtracking, Branch & Bound (LIFO-BB & FIFO-BB), String Matching (including Ukkonen's $O(n)$ Suffix Tree), Network Flow & Bipartite Matching, Geometric Algorithms, Randomized Algorithms, and Approximation Algorithms.
