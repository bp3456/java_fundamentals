public class Continuebreak 
{
    public static void main(String[] args) 
    {
        System.out.println("***********this is for break************");
        
        for(int i=1; i<=10; i++)
        {
            if(i == 6)
            {
                break;
            }
                System.out.println(i);
            
            
        }

        System.out.println("loop terminated");
        System.out.println();

        System.out.println("*******continue*******");
        
        for(int j=1; j<=10; j++)
        {
            if(j==6)
            {
            continue;
            }
            System.out.println(j);
        }
    }
    
}
