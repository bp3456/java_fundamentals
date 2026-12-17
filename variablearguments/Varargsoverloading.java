package variablearguments;

public class Varargsoverloading 
{
    static  void show(int...x)
    {
        System.out.println("int type");
    }

    static void show(double...x)
    {
        System.err.println("Double");
    }

    
    public static void main(String[] args) 
    {
        show(10,20);

        show(10.5,20.1);
    }
    
}
