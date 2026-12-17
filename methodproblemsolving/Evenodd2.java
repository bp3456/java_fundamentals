package methodproblemsolving;
import java.util.Scanner;
//static + return
public class Evenodd2 
{

    public static int evenOdd2(int number)
    {
        if(number % 2 == 0)
        {
            return 0;
        }
        else
        {
            return 1;

        }
    }


    public static void main(String[] args) 
    { 
        Scanner sc = new Scanner(System.in);

        System.out.println("Entre the number");

        int number = sc.nextInt();

        int result = evenOdd2(number);
        //int result = 0
        if(result == 0)
        {
            System.out.println("Even");
        }
        else
        {
            System.out.println("Odd");
        }

        sc.close();
    }
    
}
