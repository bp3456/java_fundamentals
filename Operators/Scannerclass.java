import java.util.*;

public class Scannerclass 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);//sc ----[  ]

        int a,b,c ;// place creaet madbeku to store the value

        System.out.println("Enter first numaber :");//"25"---String
        a = sc.nextInt();//25 

        System.out.println("Enter second number :");//"30"--string
        b = sc.nextInt();

        c = a+b;

        System.out.println("sum : "+c);

        sc.close();
        
    }
    
}
