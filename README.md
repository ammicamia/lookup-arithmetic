# Lookup Arithmetic
A Java program that performs mathematical operations (addition, multiplication, factorial) without the use of Java's built-in arithmetic operators. Operations are performed using 2D arrays as lookup tables, with user input parsed to extra the operator and numbers.

## How It's Made:
**Created with:** Java

The program parses user input from the terminal by splitting the equation string into an array, extracting the operator and numbers. Addition mimics long addition by processing digits from right to left, using the lookup table to find digit sums and carrying over values when needed. Multiplication mimics long multiplication by breaking numbers into individual digits, using the lookup table to find partial products, and shifting results based on digit position before summing them together. Factorial is calculated by repeatedly calling the multiplications method. Leading zeroes are trimmed from inputs before any operations are performed. Extensive error checking is also done to prevent crashes on misinput.

## Setup:
To run this program:
1. Download the 'lookup-arithmetic.jar' file from this repository
2. Open a terminal and run:
   ```
   java -jar lookup-arithmetic.jar
   ```
3. Wait for the "Enter equations (type 'exit' to quit):" prompt before typing anything

The program accepts inputs in the following format:

- Addition:       [number] + [number]  (e.g. 1 + 1)
- Multiplication: [number] * [number]  (e.g. 5 * 5)
- Factorial:      [number] !           (e.g. 1000 !)
- Type 'exit' to exit the program

**Input Rules**
- Numbers must only contain digits (0-9)
- Numbers and operators must be separated by spaces
- Negative numbers are not supported
