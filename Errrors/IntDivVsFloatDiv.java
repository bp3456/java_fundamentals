public class IntDivVsFloatDiv 
{

    public static void main(String[] args) 
    {
        int a = 7;
        int b = 2;

        //integer division
        System.out.println("integer Division" + (a/b));// 7/2 = 3

        //floating point division
        float x = 7;
        float y = 2;

        System.out.println("Floating Division"+(x/y));// 7/2 = 3.5

        double p = 7;
        double q = 2;

        System.out.println("double Div: "+(p/q));//3.5

        //type cast and divide
        System.out.println("float div int :"+(float)(a/b));// 3.5
        System.out.println("float div int :"+(a/(float)b));// 3.5
        System.out.println("float div int :"+((double)(a)/b));//3.5
         System.out.println("float div int :"+(a/(double)b));//3.5

        
        // any one is double or float the ans will be float/double
        System.out.println(7/2);
        System.out.println(7.0/2);
        System.out.println(7/2.0);
        System.out.println(7.0/2.0);
    }
    
}
