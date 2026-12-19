# 04. Conditional Statements in Java

## What are Conditional Statements?

Conditional statements are used to execute a particular block of code based on specified conditions.

## Types of Conditional Statements

### 1. if Statement

Executes a block of code when the condition is true.

Syntax:

```java
if (condition) {
    // Code
}
```

### 2. if-else Statement

Executes one block if the condition is true and another if it is false.

Syntax:

```java
if (condition) {
    // True block
} else {
    // False block
}
```

### 3. else-if Ladder

Used to check multiple conditions.

Syntax:

```java
if (condition1) {
    // Code
} else if (condition2) {
    // Code
} else {
    // Default code
}
```

### 4. Nested if

An if statement inside another if statement.

Syntax:

```java
if (condition1) {
    if (condition2) {
        // Code
    }
}
```

### 5. switch Statement

Used to execute one block from multiple possible cases.

Syntax:

```java
switch (value) {
    case 1:
        System.out.println("One");
        break;

    case 2:
        System.out.println("Two");
        break;

    default:
        System.out.println("Invalid");
}
```

## Important Keywords

- `if`: Checks a condition.
- `else`: Executes when the if condition is false.
- `else if`: Checks another condition.
- `switch`: Selects a case.
- `case`: Defines a possible value.
- `break`: Terminates the switch case.
- `default`: Executes when no case matches.

## Important Interview Questions

1. What are conditional statements in Java?
2. Difference between if-else and switch?
3. What is a nested if statement?
4. What is an else-if ladder?
5. What is the purpose of break in switch?
6. Is default mandatory in switch?
7. Can we use String in switch?
8. What happens if break is not used in switch?
9. Can we use multiple conditions in an if statement?
10. Difference between == and equals()?

## Practice Problems

1. Check whether a number is even or odd.
2. Check whether a number is positive, negative or zero.
3. Find the largest of three numbers.
4. Check whether a year is a leap year.
5. Calculate grades based on marks.
6. Check whether a person is eligible to vote.
7. Create a simple calculator using switch.
8. Check whether a character is a vowel or consonant.
9. Check whether a number is divisible by 5 and 11.
10. Find whether a character is uppercase or lowercase.
