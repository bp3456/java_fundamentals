public class Nestedif 
{
    public static void main(String[] args) 
    {
        //Nested if
        int age = 20;
        
        boolean medicalfit = true;

        boolean physicalpasssed = true;

        if(age >= 18)
        {
            if(medicalfit)
            {
                if(physicalpasssed)
                {
                    System.out.println("Selected");
                }
            }
        }
    }
    
}
