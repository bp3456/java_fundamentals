package methodproblemsolving;

import java.util.Scanner;
//instace +return
public class Evenoddinstance2 
{
    public int evenoddinstance(int number)
    {
        if(number % 2 == 0)
        {
            return 0;
        }
            return 1;
    }
        


    public static void main(String[] args) 
    {
        Scanner sc= new Scanner(System.in);

        System.out.println("Enter the number");

        int number = sc.nextInt();

        Evenoddinstance2 obj = new Evenoddinstance2();

        int result = obj.evenoddinstance(number);

        if (result == 0)
        {
            System.out.println("Even");
        }
        else
        {
            System.out.println("odd");
        }

        

        sc.close();
        
    }

    
}