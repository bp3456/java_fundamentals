public class Task6 
{
    public static void main(String[] args) 
    {
        int seconds = 5600;
        int hours = seconds/3600;
        int remainingseconds = seconds%3600;
        int minutes = remainingseconds/60;
        

        System.out.println("Hours : " + hours);
        System.out.println("minutes : " + minutes );
        
    }
    
}
