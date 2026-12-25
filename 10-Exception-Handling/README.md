# Exception Handling in Java

## Introduction

Exception handling is a mechanism used to handle runtime problems so that the normal flow of a program can continue when possible.

An exception is an unwanted event that interrupts the normal execution of a program.

## Types of Errors

1. Compile-time errors
2. Runtime errors
3. Logical errors

## Exception Hierarchy

```text
Object
  |
Throwable
  |
  |----------------|
  Error          Exception
                   |
             RuntimeException
```

## Important Keywords

- try: Contains code that may cause an exception.
- catch: Handles an exception.
- finally: Executes after try/catch in normal completion and most abrupt-exit cases.
- throw: Explicitly throws an exception.
- throws: Declares exceptions that a method may pass to its caller.

## Types of Exceptions

### Checked Exceptions
Checked by the compiler.

Examples:
- IOException
- SQLException
- ClassNotFoundException

### Unchecked Exceptions
Occur at runtime and are not required to be declared or caught.

Examples:
- NullPointerException
- ArithmeticException
- ArrayIndexOutOfBoundsException

## Best Practices

- Catch specific exceptions.
- Avoid empty catch blocks.
- Use meaningful exception messages.
- Do not use exceptions for normal program flow.
- Use try-with-resources for resources that implement AutoCloseable.
- Create custom exceptions when application-specific errors need to be represented.

## Learning Objective

Understand exception handling, exception hierarchy, checked and unchecked exceptions, and custom exceptions for Java interviews and backend development.
