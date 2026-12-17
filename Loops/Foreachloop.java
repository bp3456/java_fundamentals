public class Foreachloop
{
    public static void main(String[] args) 
    {
        int[]  numbers = {10,20,30,40,50};//numbers--> {10,20,30}
        
        for (int picknumber : numbers)
        {
            System.out.println(picknumber);

            //if we want number in horizontal use below
            //System.out.print(picknumber);
        }
    }
    
}
