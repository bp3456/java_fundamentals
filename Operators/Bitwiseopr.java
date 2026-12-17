public class Bitwiseopr 
{
    public static void main(String[] args) 
    {
        int x = 10;
        int y = 6;

        System.out.println("AND :"+ (x&y));
        System.out.println("OR :"+ (x|y));
        System.out.println("Xor:" + (x^y));
        
        System.out.println(~x);//-11
        System.out.println(~y);//-7

        //shifting
        System.out.println("Left shift by 1 :"+(x<<1));
        System.out.println("Left shift by 2 :"+(x<<2));
        System.out.println("Right shift by 1 :"+(x>>1));
        System.out.println("Right shift by 2 :"+(x>>2));
        System.out.println();

        //unsigned right shift
        System.out.println("unsigned Right shift");
        int z = -10;

        byte b = -10;
        System.out.println("signed rightshift by 1 :"+(z >> 1));
        System.out.println("unsigned right shift by 1 :"+(z >>> 1));

        System.out.println("Unsigned right shift by 1 :"+ (byte)(b >>> 1));
        System.out.println("Unsigned right shift by 1 :"+ (b >>> 1));
    }
    
}
