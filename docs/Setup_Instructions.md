A. Environment Setup & JVM Understanding
1. Java Installation and Configuration

JDK Version Used
java version "20.0.1" 2023-04-18
Java(TM) SE Runtime Environment (build 20.0.1+9-29)
Java HotSpot(TM) 64-Bit Server VM (build 20.0.1+9-29, mixed mode, sharing)


This confirms that Java SE 20.0.1 is installed correctly and the Java HotSpot 64-bit JVM is available for execution.

2. Understanding JVM and Java Compilation

Java programs are not executed directly from source code. The execution process involves two main steps:

.java (source file)
   ↓ javac
.class (bytecode)
   ↓ JVM
Program execution


The javac compiler converts Java source code into platform-independent bytecode.

The Java Virtual Machine (JVM) executes this bytecode on the underlying operating system.

This design allows Java applications to run on different platforms without changing the source code.

3. Java Setup Verification using Hello World

To verify that the Java environment was set up correctly, I created and executed a simple Hello World program.

HelloWorld.java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}

Compilation
javac HelloWorld.java

Execution
java HelloWorld

Output
Hello, World!


The successful output confirms that:

The Java compiler is working correctly

The JVM can execute compiled bytecode

The system is ready for Core Java application development

4. Conclusion

The Java development environment was successfully installed, configured, and verified using Java SE 20.0.1.