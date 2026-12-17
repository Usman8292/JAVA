// class Demo
// {
//     int x, y;
//     Demo()
//     {
//         System.out.println("constructor 1 executed");
//     }
//     void f1()
//     {
//         System.out.println("Function 1 executed");
//     }
// }
// public class Construct
// {
//     public static void main(String []args)
//     {
//         Demo d1=new Demo();    constructor will going on
//         Demo d2=new Demo();
//         Demo d3=new Demo();
//     }
// }
// -------------------------------------
// class Demo
// {
//     int x, y;
//     Demo()
//     {
//         x=5;
//         y=6;
//     }
//     void f1()
//     {
//         x=22;
//         y=23;
//     }
// }
// public class Construct
// {
//     public static void main(String []args)
//     {
//         Demo d1=new Demo();
//         d1.f1();
//         System.out.println(d1.x);
//         System.out.println(d1.y);
//     }
// }

// ----------------------------------

// class Demo
// {
//     int x, y;
//     Demo(int p, int q)
//     {
//         x=p;
//         y=q;
//     }
//     Demo()
//     {

//     }
// }
// public class Construct
// {
//     public static void main(String []args)
//     {
//         Demo d1=new Demo(5,6);
//         Demo d2=new Demo(7,9);
//         Demo d3=new Demo();
//     }
// }

