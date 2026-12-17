public class IncreDecre 
{
    public static void main(String[] args) 
    {
        //*******sec - 1 ********
        System.out.println("Section-1 : post Increament And Pre Increament");
        int a = 10;
        System.out.println(a++);//10 and 11
        System.out.println(a);// 11

        System.out.println(a++);//11 and 12
        System.out.println(a);//12

        System.out.println(++a);//13
        System.out.println(a);//13

        System.out.println(a++);//13
        System.out.println(a);//14
        System.out.println();


    //*********************sec - 2***********************
        System.out.println("Section - 2 Post Decrement and Pre decrement");
        
        int b = 14;

        System.out.println(b--);//14
        System.out.println(b);//13

        System.out.println(--b);//12
        System.out.println(b);//12

        System.out.println(b--);//12
        System.out.println(b);//11

        System.out.println(b--);//11
        System.out.println(b);//10
        System.out.println();

        System.out.println("Section - 3 : Assiengment with Post Increment");

        int c = 10;//11

        int d = c++;//10

        System.out.println(d);//10
        System.out.println(c);//11
        System.out.println();

        System.out.println("Section -4 Assignment with Pre Increment");

        int e = 10;

        int f = ++e;

        System.out.println(e);//11
        System.out.println(f);//11
        System.out.println();

        // Task --- take input , assign withdcrement (pre and post)

        System.out.println("Section - 5 : simple Expression");

        int g = 10;

        System.out.println(g++ + 5);//15  10 + 5 = 15
        System.out.println(g);//11

        System.out.println(++g + 5);// 17    12 + 5 = 17
        System.out.println(g);//12
        System.out.println();

        System.out.println("Section - 6 : Complex Expressions:");

        int h = 10;

        System.out.println(h++ + ++h);
        System.out.println(h++ - ++h);
        System.out.println(++h - ++h);
        System.out.println(++h - h++);
        System.out.println(h);
        System.out.println(++h - (--h));
        System.out.println(h);//

        //task mix the expression
        System.out.println();

        System.out.println("section - 7 : Char Increment");

        char ch1 = '9';

        System.out.println(ch1++);
        System.out.println(ch1);

        System.out.println(++ch1);
        System.out.println(ch1);

        System.out.println();

        System.out.println("section - 8 : char Dectrement");
        // Task character decrement

        char ch2 = 'E';
        System.out.println(ch2--);
        System.out.println(ch2);

        System.out.println(--ch2);
        System.out.println(ch2);

        System.out.println(ch2--);
        System.out.println(ch2);
        System.out.println();

        System.out.println("section - 9 : Boolean wont be complied because ++ and -- cannot be applied to boolean");
        /*boolean falg = true;
        flag++;
        ++flag;
        flag--;
        --flag;  */

        System.out.println();
        

        System.out.println("section -10 : literals Fixed value cannot be compiled");
        System.out.println("++ and -- can be applied to variables , not literals");

        /*System.out.println(10++);
        System.out.println(++10);*/
    }
}
    

