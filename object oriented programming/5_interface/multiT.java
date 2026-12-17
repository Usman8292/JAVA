// Using runnable interface
/*class process1 implements Runnable
{
    public void run()
    {
        int i;
        for(i=1; i<=0; i++)
        {
            System.out.println("process1"+i);
        }
    }
}

class process2 implements Runnable
{
    public void run()
    {
        int i;
        for(i=0; i<=10; i++)
        {
            System.out.println("process2"+i);
        }
    }
} 
class multiT
{
    public static void main(String[] args) {
        {
            process1 p1 = new process1();
            process2 p2 = new process2();

            // now we make thread
            Thread t1 = new Thread(p1);
            Thread t2 = new Thread(p2);
            // it call run function
            t1.start();
            t2.start();
        }
    }
}/* */

// Using thread class
class process1 extends Thread{
    public void run()
    {
        int i;
        for(i=0; i<=10; i++)
        {
            System.out.println("p1"+ i);
        }
    }
}

class process2 extends Thread{
    public void run()
    {
        int i;
        for(i=0; i<=10; i++)
        {
            System.out.println("p2" +i);
        }
    }
}


class multiT
{
    public static void  main(String[] args)
    {
        process1 p1 = new process1();
        process2 p2 = new process2();

        p1.start();
        p2.start();
    }
}
