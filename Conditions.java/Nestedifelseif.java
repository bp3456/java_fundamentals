import java.util.*;;

public class Nestedifelseif 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter age");

        int age = sc.nextInt();// it will be converted to string to int

        System.out.println("enter percentage");

        int percentage  = sc.nextInt();

        if(age >= 18)
        {
            if(percentage >= 90)
            {
                System.out.println("Officer");
            }
            else if(percentage >= 75)
            {
                System.out.println("Technical");
            }
            else if(percentage >= 60)
            {
                System.out.println("GD");
            }
            else
            {
                System.out.println("Not qualified");
            }
        }
        else
        {
            System.out.println("age not eligible");
        }
        sc.close();
        
    }
    
}
