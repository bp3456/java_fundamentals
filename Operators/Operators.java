public class Operators 
{
    public static void main(String[] args) 
    {
        // in java relational operation writen true or false only
        System.out.println("relational operator :");
        int e = 20;
        int f = 10;

        System.out.println(e > f);
        System.out.println(e < f);
        System.out.println(e >= f);
        System.out.println(e <= f);
        System.out.println(e == f);
        System.out.println(e != f);

        //logical operators
        System.out.println("Logical operators");
        boolean x = true;
        boolean y = false;

        System.out.println(x && y);
        System.out.println(x || y);
        System.out.println(!x);
        System.out.println(!y);

        //compound operators ---> java does automatic type casting for theese operators
        System.out.println("compound operaters");

        int h = 10;
        h += 5;

        System.out.println(h);

        h -=3;
        System.out.println(h);

        h /= 6;
        System.out.println(h);

        h *=2;
        System.out.println(h);

        h %= 3;
        System.out.println(h);


        System.out.println("Ternary operator");

        int i = 30;
        int j = 40;

        // syntax --> datatype  variable_name = (condition check)? valueIFtrue : valueIFfalse;
        int max = (i>j)? i : j;

        System.out.println(max);

        
    }
    
}
