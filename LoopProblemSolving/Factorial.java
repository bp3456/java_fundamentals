package LoopProblemSolving;

import java.util.Scanner;

public class Factorial 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number for the Factorial");
        int number = sc.nextInt();
        long fact = 1;

        for(int i=1; i<=number; i++)
        {
        fact = i*fact;
        }
        System.out.println(number+" Factorial is "+fact);
        sc.close();
    }
    
}
