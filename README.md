
# Difference-Arrays-ArrayLists

**Author:** Marcus Wiggs  
**Course:** CSC262 - Introduction to Java  
**Assignment:** Discussion 3 - Arrays vs. ArrayLists

## Overview

Arrays and ArrayLists both let us keep several values together instead of creating a separate variable for each one. The biggest difference I see is that an array has a fixed length, while an ArrayList can grow or shrink as the program runs.

An array is useful when we already know how many items we need to store. For example, if I wanted to save the names of three students, I could create a String array with three positions. I can read a value with an index, like `students[0]`, and replace a value at an existing position. However, I cannot just add a fourth position to that same array. I would need to create a new, larger array and copy the values over.

An ArrayList works differently. I can start with an empty list, add student names with `add()`, retrieve them with `get()`, and remove names with `remove()`. It also uses `size()` instead of an array's `length` to tell me how many elements are currently stored. Another difference is that arrays can hold primitive values like `int` directly, but an ArrayList uses object types such as `Integer` (Oracle, n.d.-a, n.d.-b).

For my example, I used a student roster. The array starts with three names, and I replace one name without changing the number of positions. The ArrayList starts with three names, but then I add a fourth student and remove another. The printed results make it easier to see the difference.

I would choose an array for information that stays the same size and an ArrayList when I expect the number of items to change. Arrays generally have less overhead, while ArrayLists offer more flexibility. Both are useful, but knowing the difference helps me pick the right one for the program.

## Key Differences

| Feature | Array | ArrayList |
|---|---|---|
| Size | Fixed | Dynamic |
| Data types | Primitives and objects | Objects |
| Access elements | `students[i]` | `studentList.get(i)` |
| Replace elements | `students[i] = value` | `studentList.set(i, value)` |
| Add elements | Requires available space or a new array | `add()` |
| Remove elements | Requires manual handling | `remove()` |
| Determine size | `length` | `size()` |

## Development Environment

- Java
- Visual Studio Code
- GitHub Codespaces
- Git and GitHub

## Compile and Run

Compile the program:

```bash
javac DifferenceArraysArrayLists.java
```

Run the program:

```bash
java DifferenceArraysArrayLists
```

## Program Output

```text
Array students:
James
Maria
David

Updated array student: Sarah
Array length: 3

ArrayList students:
James
Maria
David
Sarah

ArrayList size before removal: 4
After removing Maria: [James, David, Sarah]
ArrayList size: 3
```

## Conclusion

The program demonstrates that replacing an element in an array does not change its length. However, adding or removing elements from an ArrayList changes its size.

The program was successfully compiled and executed using GitHub Codespaces with an exit code of 0.

## References

Oracle. (n.d.-a). *Arrays*. The Java Tutorials.
https://docs.oracle.com/javase/tutorial/java/nutsandbolts/arrays.html

Oracle. (n.d.-b). *Class ArrayList<E>*. Java Platform, Standard Edition API Specification.
https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayList.html
