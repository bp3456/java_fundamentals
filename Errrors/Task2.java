public class Task2 
{
    public static void main(String[] args) 
    {
        int a = 50;
        int b = 70;
        
        System.out.println("value of a before swaping");
        System.out.println("value of a : " + a);
        System.out.println("value of b : " + b);
        
        a = a+b;
        b = a-b;
        a = a-b;
        

        System.out.println("\nvalue of a after swaping");
        System.out.println("value of a : " + a);
        System.out.println("value of b : " + b);

        
    }
    
}
