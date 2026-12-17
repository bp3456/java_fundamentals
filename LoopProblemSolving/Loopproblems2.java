package LoopProblemSolving;

import java.util.Scanner;

public class Loopproblems2 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");

        int number = sc.nextInt();

        int sum = 0;

        for(int i = 1; i<=number; i++)
        {
            sum = sum+i;
            
        }
        System.out.println("sum of first "+number+ " number : "+sum);
       sc.close();
        
    }
    
}
