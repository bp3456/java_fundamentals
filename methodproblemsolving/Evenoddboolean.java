package methodproblemsolving;

import java.util.Scanner;

public class Evenoddboolean 
{
    public boolean evenoddbool(int number)
    {
        if(number % 2 == 0)
        {
            return true;
        }
        else
        {
            return false;
        }
            
    }
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number");

        int number = sc.nextInt();

        Evenoddboolean obj = new Evenoddboolean();

        boolean result = obj.evenoddbool(number);

        if(result)
        {
            System.out.println("even");
        }
        else
        {
            System.out.println("odd");
        }
        sc.close();
    }
    
}
