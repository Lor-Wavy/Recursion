/*
Name: Marcus Jackson
Date: 4/3/2023
Description: Write a recursive method, power, that takes as parameters two integers and
returns the Power of the numbers.
 */
public class Main {

    public static int Power(int x, int y) // creating the method
    {
        if (y == 0)
            return 1; // if y was to equal 0 than return 1
        else if (y == 1)
            return x; // if y was to equal 1 than return x
        else
            return x * Power(x,(y - 1)); // if y is greater than 1 it is to multiple x by Power x * (y - 1)
    }
    public static void main(String[] args) {
        System.out.println("The Power of the numbers are " + Power(2, 5)); // printing the power of the numbers 
    }
}