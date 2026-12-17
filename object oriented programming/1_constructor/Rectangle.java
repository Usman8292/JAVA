// constructor overloading-- means when we make multiple constructor
// Rectangle with two constructor

class Rectangle
{
    int length, breadth;
    // default constructor
    Rectangle()  
    {
        length = 1;
        breadth = 1;
    }
    // parameterised constructor
    Rectangle(int l, int b)
    {
        length = l;
        breadth = b;

    }
    int area()
    {
        return length*breadth;
    }
    public static void main(String []args)
    {
        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle(6, 5);
        System.out.println("Area (default)=" +r1.area());
        // + use  this code (use for concatinate, adding of two string)
        System.out.println("Area(parameterised)=" +r2.area());
    }
}
