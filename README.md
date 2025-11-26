# Recursion
A program that takes parameters as integers and gives the power of the numbers


Java Recursive Power Function

This project is a single-file Java application (Main.java) that demonstrates the concept of recursion by calculating the power of a base number ($x$) raised to an exponent ($y$), or $x^y$.

The solution uses a concise recursive method to perform the multiplication.

🚀 Purpose

The primary goal of this code is to illustrate how recursive functions work by defining base cases and a recursive step to solve a mathematical problem.

Functionality: Calculates $x^y$, where $x$ is the base and $y$ is the exponent.

Example Calculation: The main method executes Power(2, 5), calculating $2^5$ (which is 32).

✨ Features

The application is implemented within a single class (Main) and includes one key static method:

1. Power(int x, int y)

This method implements the recursive logic for calculating $x^y$:

Condition

Description

Return Value

Base Case 1: y == 0

Any number raised to the power of 0 is 1.

1

Base Case 2: y == 1

Any number raised to the power of 1 is the number itself.

x

Recursive Step: y > 1

The calculation is broken down into $x$ multiplied by $x$ raised to the power of $(y-1)$.

x * Power(x, (y - 1))

The method continuously calls itself, reducing the exponent (y) by 1 in each step, until it hits one of the base cases.

🛠️ How to Run

Save: Save the code as Main.java.

Compile: Use the Java compiler (javac) in your terminal:

javac Main.java


Run: Execute the compiled class file:

java Main


📋 Example Console Output

The Power of the numbers are 32
