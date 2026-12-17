public class Nestedifelse 
{
    public static void main(String[] args) 
    {
        int age = 20;
        int height = 175;
        boolean medicalfit = true;

        if(age >= 18)
        {
            if(height >= 170)
            {
                if(medicalfit)
                {
                    System.out.println("Selected");
                }
                else
                {
                    System.out.println("notfit");
                }
            }
            else
            {
                System.out.println("Height not matched");
            }
        }
        else
        {
            System.out.println("age not matched");

        }
        
    }
    
}
