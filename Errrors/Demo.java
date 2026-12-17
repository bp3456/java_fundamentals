public class Demo {

    public static void main(String[] args)
    {
        byte b = 15;
        short s = 20;

        char c = 'A';// ---> Ask value is 65

        int i = 30;

        long l = 40l;
        float f = 50.2f;
        double d = 65.32;
        
        // for byte
        System.out.println("byte + byte :" +(b + b));
        System.out.println("byte + short :" +(b + s));
        System.out.println("byte + char :" +(b + c));
        System.out.println("byte + int :" +(b + i));
        System.out.println("byte + long :" +(b + l));
        System.out.println("byte + float:" +(b + f));
        System.out.println("byte + double :" +(b + d));
    }
    
}
