package methods;
class Instancemethods 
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
        //single object for all the methods
        Instancemethods obj = new Instancemethods();
       

        int a = 10;
        int b = 20;

        obj.greet();
        obj.printsum(a, b);
        int d = obj.getnumber();
        System.out.println(d);
        int c = obj.max(a, b);
        System.out.println(c);
    }
}

    

