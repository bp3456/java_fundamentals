package LoopProblemSolving;

public class Tables 
{
    public static void main(String[] args) 
    {
        for(int i =1; i<=3; i++)// 1 to 10 index
        {
            for(int table= 1; table<=10; table++)// 1 to 10 tables
            {
                int total = i*table;
                System.out.print(i+"*"+table+"="+total+"\t");
            }
            System.out.println();
        }
        
    }
    
}
