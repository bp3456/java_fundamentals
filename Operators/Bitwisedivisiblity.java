public class Bitwisedivisiblity 
{
    public static void main(String[] args) 
    {
        int number = 40;
        int divisor = 8;

        if(((number) & (divisor-1)) == 0)// binary 7 0000 0111
        {
            System.out.println("divisible");
        }
        else
        {
            System.out.println("not divisible");
        }
    }
    
}