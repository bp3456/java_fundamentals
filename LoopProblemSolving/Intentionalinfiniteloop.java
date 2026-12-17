package LoopProblemSolving;

public class Intentionalinfiniteloop 
{
    public static void main(String[] args) 
    {
        //takes input as true and runs infinte times
       /*  for(;;)
        {
            System.out.println("algo");
        }
        */

        // print multipules of 5
        for(int i=5; i<=25; i=i+5)
        {
            System.out.print(i+" ");
        }
        System.out.println();

        // using while loop
        int i = 5;

        while(i<=25)
        {
            System.out.print(i+" ");
            i=i+5; // i += 5;
        }
        System.out.println();

        //using do while
        int j = 5;

        do
        {
            System.out.print(j+" ");
            j = j+5;

        }
        while(j<=25);
        System.out.println();

        //print odd number ---> 1,3,5,7,9

        for (int a=1; a<=9; a = a+2 )
        {
            System.out.print(a+" ");
        }

        System.out.println();
        //print odd number ---> 1,3,5,7,9 usign while

        int b = 1;

        while(b<=9)
        {
            System.out.print(b+" ");
            b = b+2;
        }
        System.out.println();

        //print odd number ---> 1,3,5,7,9 using do while

        int c = 1;
        do
        {
            System.out.print(c+" ");
            c=c+2;
        }
        while(c<=9);
        System.out.println();

        //print numbers 10,9,8,7,6,5,4,3,2,1 (Descending order)
        for(int d=10; d>=1; d--)//or d=d-1
        {
            System.err.print(d + " ");
        }
        System.out.println();

        //print numbers 10,9,8,7,6,5,4,3,2,1 (Descending order)using while
        int k=10;

        while(k>=1)
        {
            System.out.print(k+" ");
            k--;
        }
        System.out.println();

        //print numbers 10,9,8,7,6,5,4,3,2,1 (Descending order)using do while
        int l = 10;
        do
        {
            System.out.print(l+" ");
            l--;
        }
        while(l>=1);
        System.out.println();

        // print even number in desecnding order from 10 to 2

        for(int e=10; e>=2; e=e-2)//e-=2
        {
            System.out.print(e + " ");
        }
        System.out.println();

        // print even number in desecnding order from 10 to 2 using while
        int m =10;
         while(m>=2)
         {
            System.out.print(m+" ");
            m=m-2;
         }
         System.out.println();

         // print even number in desecnding order from 10 to 2 using do while

         int n = 10;

         do
         {
            System.out.print(n+" ");
            n=n-2;
         }
         while(n>=2);
         System.out.println();

        //print square 1 to 10
        for(int f=1; f<=10; f++)
        {
            System.out.print(f*f + " ");
        }
        System.out.println();

        //print square 1 to 10 using while loop
        int o = 1;

        while(o<=10)
        {
            System.out.print(o*o+" ");
            o++;
        }
        System.out.println();
        //print square 1 to 10 using do while loop

        int p = 1;

        do
        {
            System.out.print(p*p+" ");
            p++;
        }
        while(p<=10);
        System.out.println();

        ///print cube from 1 to 10 
        for (int q=1; q<=10; q++)
        {
            System.out.print(q*q*q+" ");
        }
        System.out.println();

        //print double the values from 1 to 10
        for(int r=1; r<=10; r=r*2)
        {
            System.out.print(r+" ");
        }
        System.out.println();

        //print half the value from 100 to 1

        for(int s =64; s>=1; s=s/2)
        {
            System.out.print(s+" ");
        }
        


    }
    
}
