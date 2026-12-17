package methodproblemsolving;

import java.util.Scanner;

public class T2 
{
    public char maxOf3(int x,int y, int z)
    {
        if(x > y && x > z)
        {
            return 'a';
        }
        else if(y>x && y>z)
        {
            return  'y';
        }
        else
        {
            return 'z';
        }
            
        
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the numbers");

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        T2 obj = new T2();

        char result = obj.maxOf3(a , b , c);
        
        if(result == 'x')
        {
            System.out.println(a+" is max");
        }
        else if (result == 'y')
        {
             System.out.println(b+" is max");
        }
        else
        {
             System.out.println(c+" is max");
        }
        sc.close();
    }
    
}
