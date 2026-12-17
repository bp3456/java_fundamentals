import java.util.*;;

public class Combineconditions 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter age");
        int age = sc.nextInt();
        
        System.out.println("Enter Height In cms");
        int Height = sc.nextInt();

        System.out.println("enter percentage");
        double percentage = sc.nextDouble();

        System.out.println("Are u medically fit");
        boolean medicalfit = sc.nextBoolean();

        System.out.println("************AND(&&)*****************");

        System.out.println("(&&)---> All condition must true");

        if(age >= 18 && Height>=170 && medicalfit)
        {
            System.out.println("Eligible for army");
        }
        else
        {
            System.out.println("Not Eligible for Army");
        }

        System.out.println("************OR(||)*****************");

        System.out.println("(||)---->At least one condition must be true");

        if(percentage >= 90 || medicalfit)
        {
            System.out.println("Special consideration");
        }
        else
        {
            System.out.println("no special consideration");

        }
        // reverse boolean

        if(!medicalfit)
        {
            System.out.println("Medical test failed");

        }
        else
        {
            System.out.println("Passed");
        }

        //combine all operation
        System.out.println("combine all operation");
        if((age >= 18 && Height >= 170) && (percentage >= 60 || medicalfit))
        {
            System.out.println("final selection eligible");
        }
        else
        {
            System.out.println("Rjected");

        }
        sc.close();
    }
    
}
