# 07. Strings in Java

## What is a String?

A String is a sequence of characters used to store text in Java.

Strings are objects of the `String` class.

Example:

```java
String name = "Java";
```

## 1. Creating Strings

### Using String Literal

```java
String s1 = "Hello";
```

### Using new Keyword

```java
String s2 = new String("Hello");
```

## 2. String Immutability

Strings in Java are immutable.

This means once a String object is created, its value cannot be changed.

Example:

```java
String s = "Java";
s.concat(" Programming");

System.out.println(s);
```

Output:

```text
Java
```

To store the modified result:

```java
s = s.concat(" Programming");
```

## 3. String Pool

Java maintains a special memory area called the String Pool to reuse String literals.

Example:

```java
String a = "Java";
String b = "Java";

System.out.println(a == b);
```

Output: `true`

## 4. Important String Methods

| Method | Description |
|---|---|
| length() | Returns string length |
| charAt() | Returns character at index |
| substring() | Extracts part of string |
| equals() | Compares contents |
| equalsIgnoreCase() | Compares ignoring case |
| toUpperCase() | Converts to uppercase |
| toLowerCase() | Converts to lowercase |
| trim() | Removes leading and trailing whitespace |
| contains() | Checks substring |
| replace() | Replaces characters or sequences |
| indexOf() | Finds first occurrence |
| split() | Splits string into an array |

## 5. StringBuilder and StringBuffer

Both classes are used to create mutable character sequences.

| StringBuilder | StringBuffer |
|---|---|
| Not synchronized | Synchronized |
| Generally faster | Generally slower |
| Not thread-safe | Thread-safe |
| Mutable | Mutable |

## 6. String vs StringBuilder vs StringBuffer

| Feature | String | StringBuilder | StringBuffer |
|---|---|---|---|
| Mutable | No | Yes | Yes |
| Thread-safe | Immutable | No | Yes |
| Performance for repeated modifications | Less efficient | Efficient | Less efficient than StringBuilder |

## 7. Important Interview Questions

1. What is a String in Java?
2. Why are Strings immutable?
3. What is the String Pool?
4. Difference between == and equals()?
5. Difference between String and StringBuilder?
6. Difference between StringBuilder and StringBuffer?
7. What is the use of intern()?
8. What is the difference between concat() and +?
9. Can we reverse a String using StringBuilder?
10. Why is String immutable in Java?

## 8. Practice Problems

1. Reverse a String.
2. Check whether a String is palindrome.
3. Count vowels and consonants.
4. Count the number of words.
5. Find the frequency of each character.
6. Remove spaces from a String.
7. Check whether two Strings are anagrams.
8. Find duplicate characters.
9. Find the first non-repeating character.
10. Remove duplicate characters.
11. Find the longest word in a sentence.
12. Check whether a String contains only digits.
