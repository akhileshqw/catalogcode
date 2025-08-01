# Catalog Placements Assignment Solution

This repository contains a Java solution for the Catalog Placements Assignment. The solution reads polynomial roots from JSON files, decodes values in different bases, and calculates the secret coefficient using Lagrange interpolation.

## Problem Description

The problem involves finding the coefficients of a polynomial given a set of roots. Each root is provided as a pair (x, y) where y is encoded in a specific base. The goal is to decode these values and find the secret coefficient (constant term) of the polynomial.

## Solution Approach

1. **Reading JSON Input**: The solution includes a custom JSON parser to read input files without external dependencies.
2. **Decoding Y Values**: It decodes the Y values from their respective bases.
3. **Finding the Secret**: It uses Lagrange interpolation to find the constant term of the polynomial.

## Requirements

- Java 8 or higher

## How to Compile and Run

### Using Java Directly

1. Compile the Java file:
   ```
   javac Main.java
   ```

2. Run the application:
   ```
   java Main
   ```

## Test Cases

The solution includes two test cases:

1. **Test Case 1**: A simple example with 4 roots and a polynomial of degree 2.
2. **Test Case 2**: A more complex example with 10 roots and a polynomial of degree 6.

## Implementation Details

- The solution includes a custom JSON parser to avoid external dependencies.
- BigInteger is used to handle large numbers that might occur in the calculations.
- Lagrange interpolation is implemented to find the polynomial coefficients.

## Output

The program outputs the decoded roots and the calculated secret coefficient for each test case.