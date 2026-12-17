import java.util.Scanner;

public class T5 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the number");

        int number = sc.nextInt();

        switch (number)
        {
            case 1:
                System.out.println("januvary");
                break;

            case 2:
                System.out.println("Febravary");
                break;

            case 3:
                System.out.println("March");
                break;

            case 4:
                System.out.println("April");
                break;

            case 5:
                System.out.println("May");
                break;

            case 6:
                System.out.println("june");
                break;

            case 7:
                System.out.println("july");
                break;

            case 8:
                System.out.println("August");
                break;

            case 9:
                System.out.println("Septamber");
                break;

            case 10:
                System.out.println("October");
                break;

            case 11:
                System.out.println("November");
                break;

            case 12:
                System.out.println("December");
                break;

            default:
                System.out.println("invalid number");
        }
        sc.close();
    }
    
}
