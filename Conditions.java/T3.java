import java.util.Scanner;

public class T3 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter a number");

        int number = sc.nextInt();

        if(number >= 0)
        {
            System.out.println("Positive number");
        }
        else
        {
            System.out.println("negative number");
        }
        sc.close();
        
    }
    
}
