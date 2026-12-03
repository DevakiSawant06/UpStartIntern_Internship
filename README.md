# How to Run a Java Program

This guide explains how to compile and run a Java program using the terminal or command prompt.

## 1. Install Java

Download and install the Java Development Kit (JDK) from the official website:

https://www.oracle.com/java/technologies/downloads/

After installation, verify that Java is installed correctly.

Open the terminal or command prompt and run:

```bash
java -version
```

Check the Java compiler:

```bash
javac -version
```

If both commands display a version number, Java is ready to use.

## 2. Create a Java File

Create a file with the `.java` extension.

For example:

```text
HelloWorld.java
```

Write the following program inside the file:

```java
public class HelloWorld {

    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }

}
```

**Note:** The filename must match the public class name.

## 3. Open the Terminal

Open the terminal or command prompt in the folder containing your Java file.

Alternatively, navigate to the folder using the `cd` command:

```bash
cd path/to/your/project
```

## 4. Compile the Java Program

Use the following command to compile the program:

```bash
javac HelloWorld.java
```

If the program has no compilation errors, Java creates a file named:

```text
HelloWorld.class
```

This file contains the bytecode that the Java Virtual Machine (JVM) executes.

## 5. Run the Java Program

Execute the compiled program using:

```bash
java HelloWorld
```

Output:

```text
Hello, World!
```

**Important:** Do not include the `.java` or `.class` extension when running the program.

## 6. Run a Java Program with User Input

If your program uses the `Scanner` class to accept user input, run it normally:

```bash
java HelloWorld
```

The program will execute and wait for the user to enter the required input.

## 7. Quick Reference

| Command | Purpose |
|---|---|
| `java -version` | Check Java installation |
| `javac -version` | Check Java compiler |
| `javac FileName.java` | Compile a Java program |
| `java ClassName` | Run a Java program |

## 8. Common Errors

**Error: `javac is not recognized`**

This usually means the JDK is not installed correctly or its `bin` directory is not included in the system PATH.

**Error: `Could not find or load main class`**

Make sure you are running the command from the correct folder and using the correct class name.

**Error: `class HelloWorld is public, should be declared in a file named HelloWorld.java`**

The Java filename must match the public class name, including capitalization.

## Conclusion

To run a Java program, follow these two main steps:

1. Compile the source file using `javac`.
2. Execute the compiled class using `java`.

Example:

```bash
javac HelloWorld.java
java HelloWorld
```
