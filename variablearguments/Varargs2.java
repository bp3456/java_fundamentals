package variablearguments;
// pasing different datatypes separatly using var args
public class Varargs2 
{
    static void student(String name , int age,int...marks)
    {
        System.out.println(name);

        System.out.println(age);

        for (int m :marks) 
        {
            System.out.println(m+" ");
            
        }
    }

    public static void main(String[] args) 
    {
        student("Rohith",21,70,80,90);
        
        student("Amith",22,65,75);
    }
    
}
