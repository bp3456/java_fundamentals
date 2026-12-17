import java.util.*;

public class T6 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number");
        int a = sc.nextInt();

        System.out.println("Enter a second number");
        int b = sc.nextInt();

        System.out.println("Enter a number to do operations");
        System.out.println("1.Addition");
        System.out.println("2.Subtraction");
        System.out.println("3.Multiplication");
        System.out.println("4.Division");
        System.out.println("5.Modulus");
        int number = sc.nextInt();
        

        int result;

        switch (number)
        {
            case 1 :
                result = a+b;
            break;

            case 2 :
                result =a-b;
            break;

            case 3 :
                result =a*b;
            break;

            case 4 :
                result =a/b;
            break;

            case 5 :
                result =a%b;
            break;

            default:
                System.out.println("not a valid number");
 
            return ;
        }
        
        System.out.println("result :" +result);
        sc.close();
        
    }
    
}
