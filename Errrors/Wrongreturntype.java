public class Wrongreturntype {
    
    

    public static void main(String[] args) {
        
        int age = 25;
        //int age = 30; duplictae local variable 

        //fix1 --> change variable name
        int Age = 30;

        System.out.println(age);
        System.out.println(Age);

        //fix 2  ---> update
        int age1 = 20;
        
        System.out.println(age1);

        // type mismatch
        int x = 1;
        //int y = x; 

        // fix int y = x

        System.out.println(x);
    }
}
