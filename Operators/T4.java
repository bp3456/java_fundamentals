import java.util.Scanner;

public class T4 
{
    public static void main(String[] args) 
    {
        System.out.println("Enter number to check whether the number will divided by 2");

        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();

        if((number & 1)==0)
        {
            System.out.println("yes it is divisible by 2");
        }
        else
        {
            System.out.println("not divisible by 2");
        }
        sc.close();
    }
    
}
