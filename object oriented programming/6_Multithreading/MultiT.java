//  first using runnable interface
// class process1 implements Runnable
// {
//     // void f1()
//     public void run()
//     {
//     int i;
//     for(i=1; i<=10; i++)
//     {
//     System.out.println("process1:" +i);
//     }
//     }
// }
// class process2 implements Runnable
// {
//     // void f1()
//     public void run()
//     {
//     int i;
//     for(i=1; i<=10; i++)
//     {
//     System.out.println("process2:" +i);
//     }
//     }
// }
// class MultiT
// {
//     public static void main(String []args)
//     {
//         process1 p1=new process1();
//         process2 p2=new process2();
//         // now we make thread object for connect to p1 and p2
//         Thread t1 = new Thread(p1);
//         Thread t2 = new Thread(p2);
//         // now we will start
//         t1.start();
//         t2.start();
//     }
// }

//  now use thread class
class process1 extends Thread
{
    // void f1()
    public void run()
    {
    int i;
    for(i=1; i<=10; i++)
    {
    System.out.println("process1:" +i);
    }
    }
}
class process2 extends Thread
{
    // void f1()
    public void run()
    {
    int i;
    for(i=1; i<=10; i++)
    {
    System.out.println("process2:" +i);
    }
    }
}
class MultiT
{
    public static void main(String []args)
    {
        process1 p1=new process1();
        process2 p2=new process2();
        // we not need to make the object of thread in case of thread
        p1.start();
        p2.start();
        
    }
}