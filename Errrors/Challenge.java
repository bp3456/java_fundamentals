public class Challenge {

    public static void main(String[] args) {
        
        byte a = 6;
        // int i = a;  //it will compile ---> yes and it run
        byte b = 3;
        byte c = (byte)(a+b); // by defult the java stores integer to int so we have to tell jvm that convert to byte

        System.out.println(c);
    }
    
}
 