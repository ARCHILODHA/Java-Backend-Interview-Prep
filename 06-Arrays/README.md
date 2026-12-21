# 06. Arrays in Java

## What is an Array?

An array is a collection of elements of the same data type stored in a single variable.

Arrays have a fixed size in Java.

### Syntax

```java
dataType[] arrayName = new dataType[size];
```

Example:

```java
int[] numbers = new int[5];
```

## Types of Arrays

1. One-Dimensional Array
2. Two-Dimensional Array
3. Multidimensional Array

## Array Declaration and Initialization

```java
int[] arr = {10, 20, 30, 40, 50};
```

Accessing elements:

```java
System.out.println(arr[0]);
```

Array indexing starts from 0.

## Important Array Properties

| Property | Description |
|---|---|
| Length | Fixed size |
| Indexing | Starts from 0 |
| Data | Same data type |
| Access | Using index |
| Length property | arr.length |

## Common Array Operations

- Traversal
- Insertion
- Deletion
- Searching
- Sorting
- Updating

## Time Complexities

| Operation | Time Complexity |
|---|---|
| Access | O(1) |
| Traversal | O(n) |
| Linear Search | O(n) |
| Binary Search | O(log n) |
| Bubble Sort | O(n²) |

## Important Interview Questions

1. What is an array?
2. Why does array indexing start from zero?
3. What is the difference between an array and ArrayList?
4. Can we change the size of an array?
5. What is a multidimensional array?
6. What is the difference between arr.length and String.length()?
7. What is linear search?
8. What is binary search?
9. Why must an array be sorted for binary search?
10. What is the time complexity of accessing an array element?

## Practice Problems

1. Find the sum of array elements.
2. Find the largest and smallest elements.
3. Reverse an array.
4. Search for an element.
5. Sort an array.
6. Find the second-largest element.
7. Remove duplicates from a sorted array.
8. Find the missing number.
9. Find duplicate elements.
10. Rotate an array.
