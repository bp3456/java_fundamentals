package methods;
//1static methods
public class Methods 
{
    public static void greet()// no args no return method
    {
        System.out.println("Hello");
    }

    public static void printsum(int x, int y) // Arguments , no return (its printing)
    {
        int sum = x+y;
        System.out.println(sum);
    
    }

    public static int getnumber() //no arguments but returns
    {
        return 100;
        
    }
    
    public static int max(int a,int b) //arguments and returns
    {
        if(a > b)
            return a;
        else
            return  b;
    }

    public static void main(String[] args) 
    {
        int a = 10;
        int b = 20;
        greet();
        printsum(a, b);
        int d =getnumber();
        System.out.println(d);
        int c = max(a, b);
        System.out.println(c);
    }
}
