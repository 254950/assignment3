Sorting and Searching Algorithm Analysis

Algorithms Used

Bubble Sort — O(n²)
Merge Sort — O(n log n)
Binary Search — O(log n)

Purpose:
The goal of this project is to compare sorting and searching algorithms by measuring their execution time.

Implementation:
The project is implemented in Java using classes:
Sorter (sorting algorithms)
Searcher (search algorithm)
Experiment (performance testing)
Main (runs the program)

Execution time is measured using System.nanoTime()
Arrays of different sizes were tested:

Small (10 elements)
Medium (100 elements)
Large (1000 elements)

Results:
Merge Sort is significantly faster than Bubble Sort on large arrays
Bubble Sort is slow due to nested loops
Binary Search is very fast and efficient

Analysis:
Which sorting algorithm is faster?
Merge Sort, because it has time complexity O(n log n)

How does performance change with input size?
The larger the array, the longer the execution time

How do algorithms perform on sorted vs unsorted data?
Sorting is faster on already sorted data

Do results match theoretical Big-O complexity?
Yes, the results match expected time complexity

Which search algorithm is more efficient?
Binary Search

Why does Binary Search require sorted data?
Because it divides the array into halves

Screenshot:
![img.png](img.png)

Reflection:
This project helped me understand the difference between simple and efficient algorithms and how performance changes with input size.