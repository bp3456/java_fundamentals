package methodproblemsolving;

import java.util.Scanner;

//instace + void
public class Evenoddinstance 
{
    public void evenoddinstance(int number)
    {
        if(number % 2 == 0)
        {
            System.out.println("even");
        }
        else
        {
            System.out.println("odd ");
        }

    }


    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println(" Enter the number");

        int number = sc.nextInt();

        Evenoddinstance obj = new Evenoddinstance();

        obj.evenoddinstance(number);

        sc.close();

    }
    
}
