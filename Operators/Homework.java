import java.util.*;

public class Homework 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        int a,b;

        System.out.println("Enter the firts number :");
        a = sc.nextInt();

        System.out.println("Enter the Second number :");
        b = sc.nextInt();


        System.out.println("Addition :"+ (a+b));
        System.out.println("subtraction :"+ (a-b));
        System.out.println("multiplication :"+ (a*b));
        System.out.println("division :"+ (a/b));
        System.out.println("Modulus :"+ (a%b));

        sc.close();

        
    }
    
}
