package methods;
// different arguments
public class MethodOverloading 
{
    public static  void show()
    {
        System.out.println("Hi");
    }

    public static  void show(int a)
    { 
        System.out.println("One Integer");
    }
    public static void show(int a,int b)
    {
        System.out.println("Two integer");
    }
    
    //different data types
    public static void display(int a)
    {
        System.out.println("int");

    }

    public  static  void display(double a)
    {
        System.out.println("double");
    }
     public  static  void display(float a)
    {
        System.out.println("float");
    }
     public  static  void display(char a)
    {
        System.out.println("char");
    }
     public  static  void display(String a)
    {
        System.out.println("String");
    }

    //different order of parametes

    public  static  void print(int a, double b)
    {
        System.out.println("int,double");
    }
    public  static  void print(double a,int b)
    {
        System.out.println("double,int");
    }

    // mix of everything
    public  static  void add()
    {
        System.out.println("No args");
    }
     public  static  void add(int a )
    {
        System.out.println("One integer");
    }
     public  static  void add(int a, int b)
    {
        System.out.println("Two integers");
    }
     public  static  void add(double a , double b)
    {
        System.out.println("Two doubles");
    }

    // atomatic type Promotion
    public static void type(int y)
    {
        System.out.println("int");
    }
     public static void type(double y)
    {
        System.out.println("double");
    }

    // Exact match gets first priority
    public static void Exact(int a)
    {
        System.out.println("int");   
    }
    public static void Exact(long a)
    {
        System.out.println("long");   
    }

    // return type change ---> return type doesnt matter
    // compiler thinks which add should i call? -- kind od ambiguity
    // add1(int ,int) --> int OR add1(int,int) --> double
    // same method names and parameters
    public static int add1(int a,int b)
    {
        return a+b;
    }

    // public static double add1(int a, int b)
    // {
    //     return a+b;
    // }

    //character promotion
    public static void show1(int a )
    {
        System.out.println("int");
    }
     public static void show1(char a )
    {
        System.out.println("char");
    }

    // parameters name dont matter
    public static void display1(int x)
    {

    }
    //error --> parameter name doesnt matter
    // public static void display1(int y)
    // {

    // }


    // ambiguity
    public static void show2(float a)
    {
        System.out.println("float");
    }

     public static void show2(double a)
    {
        System.out.println("double");
    }
    

    public static void main(String[] args) 
    {
        show();//no args
        show(10);// single argument
        show(10,20);//double argument
        //show(10,20,30) error
        System.out.println();

        display(10);
        display(10.2);
        display(20.3);
        display('A');
        display("java");
        
        print(10,20.5); //int , double
        print(10.5,5); // double,int

        add();
        add(10);
        add(10,20 );
        add(5.5,6.5 );

        byte b = 10;
        short s = 20;
        float f = 30.5f;

        type(b);
        type(s);
        type(f);

        int x = 10;
        long y = 20;

        Exact(x);
        Exact(y);

        int result = add1(10, 20);
        System.out.println(result);

        char ch ='A';
        show1(65);
        show1(ch);

        show2(10);

    }
    
}
