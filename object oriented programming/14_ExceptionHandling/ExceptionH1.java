/*class ExceptionH1
{
    public static void main(String[] args)
    {
        String s1 = null;
        try{
            System.out.println(s1.length());
        }
        catch(NullPointerException n1)
        {
            System.out.println(n1.getMessage());
        }
        System.out.println("A");
        try{
            System.out.println(5/0);
        }
        catch(ArithmeticException e1)
        {
            System.out.println(e1.getMessage());
        }
        System.out.println("B");
    }
}/* */

// in one try we can make many catches.

class ExceptionH1
{              
    public static void main(String[] args)
    {
        String s1 = null;
        try{
            System.out.println(5/0);
            System.out.println(s1.length());
        }
        catch(NullPointerException n1)
        {
            System.out.println(n1.getMessage());
        }
        catch(ArithmeticException e1)
        {
            System.out.println(e1.getMessage());
        }
        System.out.println("A");

    }
}