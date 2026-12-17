  public class Error {


    static  int add() // fix 2: instead of int wright string
    {
        // return "Hello";
        //fix 1
        return 100; // wrong return type
    }
    // String cannot be resolved
    public static void main(String[] args)
    {
        //1, syntax error ----> it will given by complier

        //2, semantic error  --->logical error ---> code id compiled and run
        //output is not same as expected output
        // who gives? --->given by JVM

        int a = 5;
        int b = 2;

        int area = 2*(a+b);// logic error 
        //fix ---> (a*b)
        System.out.println(area);

        //3, Wrong return type
        System.out.println(add());
    }
}