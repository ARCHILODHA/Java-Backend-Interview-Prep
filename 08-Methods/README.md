# 08. Methods in Java

## What is a Method?

A method is a block of code that performs a specific task. It executes when it is called.

Methods help in:
- Code reusability
- Code organization
- Reducing code duplication
- Improving readability
- Simplifying debugging

## 1. Method Syntax

```java
returnType methodName(parameters) {
    // Method body
    return value;
}
```

Example:

```java
public static int add(int a, int b) {
    return a + b;
}
```

## 2. Types of Methods

### Based on Return Value

1. Method with no parameters and no return value.
2. Method with parameters and no return value.
3. Method with no parameters and a return value.
4. Method with parameters and a return value.

### Based on Declaration

1. Static Methods
2. Non-Static Methods

## 3. Static vs Non-Static Methods

| Static Method | Non-Static Method |
|---|---|
| Belongs to the class | Belongs to an object |
| Called using class name | Called using an object |
| No object required | Object required |
| Can directly access static members | Can access both static and instance members |

## 4. Method Overloading

Method overloading means defining multiple methods with the same name but different parameter lists.

Methods can differ by:
- Number of parameters
- Type of parameters
- Order of parameter types

Changing only the return type is not sufficient for overloading.

## 5. Pass by Value

Java is always pass-by-value.

When primitive values are passed, a copy of the value is passed.

When objects are passed, a copy of the reference is passed.

## 6. Recursion

Recursion occurs when a method calls itself.

Every recursive method should have:
- Base condition
- Recursive call

## 7. Varargs

Varargs allow a method to accept a variable number of arguments.

Syntax:

```java
public static void display(int... numbers) {
    // Code
}
```

## 8. Important Interview Questions

1. What is a method in Java?
2. What is method overloading?
3. Can we overload the main method?
4. Difference between static and non-static methods?
5. What is recursion?
6. What is a base condition?
7. Is Java pass-by-value or pass-by-reference?
8. Can a method return multiple values directly?
9. Can a static method access instance variables directly?
10. Can we overload methods by changing only the return type?
11. What are varargs?
12. What is the difference between parameters and arguments?

## 9. Practice Problems

1. Create a method to add two numbers.
2. Create a method to find the largest of two numbers.
3. Create a method to check even or odd.
4. Create a method to calculate factorial.
5. Create a method to check prime numbers.
6. Create overloaded methods for addition.
7. Calculate factorial using recursion.
8. Print Fibonacci series using recursion.
9. Demonstrate pass-by-value.
10. Create a method using varargs.
