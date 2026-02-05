Program requirements:

The program must launch, execute, and produce results correctly. It must not return errors. The program must be functional at the time of testing; the fact that it was working five minutes ago, at home, or in a parallel universe is no excuse.
The expression must be evaluated in accordance with the rules for evaluating mathematical expressions (the order of operations must be observed, etc.).
The program must use mathematical functions from the Java standard library.
Calculation of the next element of a two-dimensional array must be implemented as a separate static method.
The result of evaluating the expression must be output to the standard output stream as a matrix with elements in the format specified in the option. Implement the matrix output as a separate static method.
The program must be packed into an executable jar archive.
The program execution must be demonstrated on the server helios.
Notes:

If the option suggests identical array names, add "1" to the name of one of them.
If the calculation sometimes results in NaN, it might be as expected.
Enter the option: 21232
Create a one-dimensional array of type short. Fill it with odd numbers from 5 to 21 inclusive in ascending order.
Create a one-dimensional float array x . Fill it with 17 random numbers ranging from -13.0 to 6.0.
Create a two-dimensional array b of size 9x17. Calculate its elements using the following formula (where x = x[j])
a) b[i][j]=tan((π⋅3x​)2)
b) double result = Math.log(Math.pow(2 * Math.pow((Math.PI / 2) * Math.abs(x), x),2));
c) double inner = Math.tan( Math.pow((x - 4) / x, x)); double exponent = (3.0 / 4.0) * (Math.asin((x - 3.5) / 19.0) - 1); double result = Math.pow(Math.cbrt(inner), exponent);
4. Print the resulting array in two-decimal format.

