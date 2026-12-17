public class Narrowing 

{
    public static void main(String[] args) 
    {
        double  a=123.75;

        int i = (int)(a); //type casting -->narrowing

        short s = (short)(a);

        byte b = (byte)(a);

        int j = 130 ; 
        byte h = (byte)(j);

        System.out.println(a);
        System.out.println(i);
        System.out.println(s);
        System.out.println(b);
        System.out.println(h);
    }
    
}
