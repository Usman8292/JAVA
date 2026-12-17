interface i1
{
    int x=6;

    void f1();
    //  in inside the interface we never define the function. Because the function of interface by default is public and static 
    static void f2()
    {
        System.out.println(x);
    }
}
interface i2 extends i1
{
    int x=9;
    int y=2;
    static void f2()
    {
        System.out.println(x);
    }
}
class c1 implements i2
{
    public void f1()
    {

    }
    public void f3()
    {

    }
}
class InterF
{
    public static void main(String []args)
    {
        i2.f2();
        // c1 C1=new c1();
        // System.out.println(C1.x);
        // i1.f2();
    }
}