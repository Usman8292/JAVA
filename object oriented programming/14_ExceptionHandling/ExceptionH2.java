/*class ExceptionH2
{
    public static void main(String[] args)
    {
        System.out.println("A");
        String s1 = null;
        try{
            System.out.println(s1.length());
        }
        catch(ArithmeticException e1)
        {

        }
        catch(ArrayIndexOutOfBoundsException e1)
        {

        }
        // Exception come or not come not effect in finnaly
        finally{
            System.out.println("B");
        }
    }
}/* */



class ExceptionH2
{
    public static void main(String[] args)
    {
        // try and catch should be together
        try{
            System.out.println(5/0);

        }
        catch(NullPointerException e1)
        {

        }
        finally{
            System.out.println("Z");
        }
        System.out.println("A");
        String s1 = null;
        try{
            System.out.println(s1.length());
        }
        catch(ArithmeticException e1)
        {

        }
        catch(ArrayIndexOutOfBoundsException e1)
        {

        }
        // Exception come or not come not effect in finnaly
        finally{
            System.out.println("B");
        }
    }
}
