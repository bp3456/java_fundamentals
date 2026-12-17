public class first 
{

        public static void main(String[]args)
        {
                int a = 10;
                int b = 20;
                int temp;

              
                 System.out.println("Values before swapping");
                 System.out.println("a ="+a+", b =" + b);
           
 
                 temp = a;      
                 a = b;
                 b = temp;
 
                System.out.println("\nValues after swapping");
                System.out.println("a ="+a+", b =" + b);
                

        }
}