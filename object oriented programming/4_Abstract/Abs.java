abstract class Demo
{
    int x, y;
    void f1()
    {
        x=5;
        y=2;
    }
    abstract void f2();
    Demo()
    {
        System.out.println("parents constructor");
    }
    // when we make a function with abstract then do not use of bracket only use of secmicolon.
}
class Demo2 extends Demo
{
    int z;
    void f3()
    {
        z=8;
    }
    void f2()
    {

    }
    Demo2()
    {
        System.out.println("child constructor");
    }
}
class Abs
{
    public static void main(String []args)
    {
        // Demo1 d1 = new Demo1();not make object of abstract class
        Demo2 d2 = new Demo2();
    }
}
