public class Widning {
    
    public static void main(String[] args) {
        
        byte a = 10;

        int i = a; // any loss no loss

        long l = i; //int  long no loss 

        float f = i;//int--->float no loss

        double d = i; // no loss 

        System.out.println(a);
        System.out.println(i);
        System.out.println(l);
        System.out.println(f);
        System.out.println(d);
    }
}
