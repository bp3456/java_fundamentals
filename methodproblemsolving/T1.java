package methodproblemsolving;

import java.util.Scanner;
// is plaindrome
public class T1 
{
    public boolean ispalindrome(int number)
    {   
        int originalnumber = number;
        int reverse = 0;
        while(number>0)
        {
            int lastnumber = number%10;
            reverse = reverse*10+lastnumber;
            number= number/10;
        }

        if(originalnumber==reverse)
        {
            return true;
        }
            return false;
        

    }
        
    
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the numbers");

        int number = sc.nextInt();

        T1 obj = new T1();

        boolean result = obj.ispalindrome(number);

        if(result)
        {
            System.out.println("yes palindrome");
        }
        else
        {
             System.out.println("nope not a palindrome");
        }
           

        
        sc.close();
        
    }
    
}
