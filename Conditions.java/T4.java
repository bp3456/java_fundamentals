import java.util.Scanner;

public class T4 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        int a,b,c ;

        System.out.println("Enter a  numbers with one space");

        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();

        if(a > b && a > c)
        {
            System.out.println(a+" is the gretest");
        }
        else if(b>c && b>a)
        {
            System.out.println(b+" is the gretest");
        }
        else
        {
            System.out.println(c+" is the gretest");
        }
        sc.close();

        
    }
    
}
