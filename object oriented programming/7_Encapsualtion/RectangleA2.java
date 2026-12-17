/*class Rectangle
{
    public int length;
    public int breadth;
    int area()
    {
        return length * breadth;
    }
}
class RectangleA2
{
    public static void main(String[] args)
    {
        Rectangle r1 = new Rectangle();
        r1.length = 2;
        r1.breadth = 4;
        System.out.println("Area of r1:"+ r1.area());
    }
}/* */
//we cannot directly access but we can access with the setter and getter method

class Rectangle
{
    private int length;
    private int width;
    public void setLength(int len)
    {
        length = len;
    }
    public int getLength()
    {
        return length;
    }
    public void setWidth(int wid)
    {
        width = wid;
    }
    public int getWidth()
    {
        return width;
    }
    int area()
    {
        return length * width;
    }
}

class RectangleA2
{
    public static void main(String[] args)
    {
        Rectangle r1 = new Rectangle();
        r1.setLength(2);
        r1.setWidth(3);
        System.out.println("Length of r1; " + r1.getLength());
        System.out.println("Length of r1; " + r1.getWidth());
        System.out.println("area of r1; " + r1.area());
    }
    
}
