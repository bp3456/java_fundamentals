import java.util.Scanner;

public class T9 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the first PIN number");
        int a = sc.nextInt();

        System.out.println("Enter the Second PIN number");
        int b = sc.nextInt();

        System.out.println("Enter the Third PIN number");
        int c = sc.nextInt();

        System.out.println("Enter the fourth PIN number");
        int d = sc.nextInt();

        if(a == 5)
        {
            if(b == 4)
            {
                if(c == 4)
                {
                    if(d == 6)
                    {
                        System.out.println("Login Successfull");
                    }
                    else
                    {
                        System.out.println("Wrong PIN");
                    }
                }
                else
                {
                    System.out.println("Wrong PIN");
                }
            }
            else
            {
                System.out.println("Wrong PIN");
            }

        }
        else
        {
            System.out.println("Wrong PIN");
        }
        sc.close();
        
    }
    
}
