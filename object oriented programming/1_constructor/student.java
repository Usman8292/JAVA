// class student
// {
//     String name;
//     int age;
//     int percentage = 45;
//     static void run()
// {
//     System.out.println("It is executed");
// }
// student()
// {
//     name = "unknown";
//     age = 18;

// }
// void display()
// {
//     System.out.println("Name:" + name);
//     System.out.println("Age:" + age);
//     System.out.println("percentage:" + percentage);
// }


// public static void main(String[] args)
// {
//     student.run();
//     student s1 = new student();
//     s1.display();
// }
// }


// constructor overloading
class RectangleMain
{
    private int length;
    private int width;
    RectangleMain()
    {
        length = 2;
        width = 2;
    }
    RectangleMain(int length, int width)
    {
        this.length = length;
        this.width = width;
    }
    RectangleMain(int dim)
    {
        this.length = dim;
        this.length = dim;
    }
    public void setLength(int len)
    {
        if(len>0)
        {
            length = len;
        }
        else
        {
            System.out.println("Invalid value for length");
            length = 1;
        }
    }

    public int getLength()
    {
        return length;
    }
    public void setWidth(int width)
    {
        this.width = width;
    }
    public int getWidth()
    {
        return width;
    }
    int area()
    {
        return length*width;
    }
}

class Rectangle
{
    public static void main(String[] args)
    {
        Rectangle r1 = new Rectangle();
        System.out.println("Length of r1: "+r1.getLength());
        System.out.println("Width of r1: "+r1.getWidth());
        System.out.println("area of r1: "+r1.area());
    }
}
