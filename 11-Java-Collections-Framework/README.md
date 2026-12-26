# Java Collections Framework

## Introduction

The Java Collections Framework is a set of interfaces and classes used to store, manage, and manipulate groups of objects.

It provides ready-made data structures such as lists, sets, queues, and maps.

## Collections Framework Hierarchy

```text
Iterable
   |
Collection
   |
   |----------------------|
   |          |           |
  List       Set        Queue
   |          |           |
ArrayList  HashSet   PriorityQueue
LinkedList TreeSet   LinkedList
Vector     LinkedHashSet
Stack

Map (Separate hierarchy)
 |
 |----------------------------|
HashMap    LinkedHashMap    TreeMap
```

## Main Interfaces

### List
- Maintains insertion order.
- Allows duplicate elements.
- Examples: ArrayList, LinkedList, Vector.

### Set
- Does not allow duplicate elements.
- Examples: HashSet, LinkedHashSet, TreeSet.

### Queue
- Designed for processing elements in a particular order.
- Examples: PriorityQueue, LinkedList.

### Map
- Stores key-value pairs.
- Keys must be unique.
- Examples: HashMap, LinkedHashMap, TreeMap.

## Important Concepts

- Iterator
- Comparable
- Comparator
- Generics
- Collections utility class
- Sorting and searching

## Learning Objective

Understand Java collection interfaces, implementation classes, internal working, time complexity, and their applications in backend development and technical interviews.
