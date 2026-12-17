package methodproblemsolving;

public class Methodscallingmethods 
{

    public static void greet()
    {
        System.out.println("welcome to algorithms");
    }

    public static void welcome()
    {
        System.out.println("welcome");
        greet();

        System.out.println("welcome method end");
    }

    public static void main(String[] args) 
    {
        System.out.println("main starts");
        welcome();

        System.out.println("Main ends");
        
    }

    
}
