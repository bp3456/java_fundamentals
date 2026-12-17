package methods;
public class Oneobjectforonemethod 
{
   
    public void greet()// no args no return method
    {
        System.out.println("Hello");
    }

    public void printsum(int x, int y) // Arguments , no return (its printing)
    {
        int sum = x+y;
        System.out.println(sum);
    
    }

    public int getnumber() //no arguments but returns
    {
        return 100;
        
    }
    
    public int max(int a,int b) //arguments and returns
    {
        if(a > b)
            return a;
        else
            return  b;
    }

    public static void main(String[] args) 
    {
        //one object for one methods
        Instancemethods obj1 = new Instancemethods();

        int a = 10;
        int b = 20;

        obj1.greet();

        Instancemethods obj2 = new Instancemethods();
        obj2.printsum(a, b);

        Instancemethods obj3 = new Instancemethods();
        int d = obj3.getnumber();
        System.out.println(d);

        Instancemethods obj4 = new Instancemethods();
        int c = obj4.max(10, 20);
        System.out.println(c);
    }
}

    


    

