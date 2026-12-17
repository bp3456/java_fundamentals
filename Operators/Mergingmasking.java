public class Mergingmasking 
{
    public static void main(String[] args) 
    {
        //Merging
        System.out.println("Merging");

        int first = 5; // 00000101
        int second = 10; // 00001010

        int result = (first << 4 | second);

        System.out.println(result);

        // Masking
        System.out.println("Masking");

        int number = 90; // binary for 90 -->      00000000 00000000 00000000 01011010

        int result1 = number & 15;//binary 50 -->  00000000 00000000 00000000 00001111

        System.out.println(result1);//& value is-> 00000000 00000000 00000000 00001010
                                                   
         //int result1 = number & 15; ans is -->   2^1 +2^3 = 10


    }
    
}
