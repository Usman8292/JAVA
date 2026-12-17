/*class A extends Thread{
    public void show(){
        for(int i=1; i<=10; i++){
            System.out.println("hi");
        }
    }
}

class B extends Thread{
    public void show(){
        for(int i=1; i<=10; i++){
            System.out.println("Hello");
        }
    }
}


public class Demo{
    public static void main(String[]  args){
        A obj1 = new A();
        B obj2 = new B();

        obj1.show();
        obj2.show();
    }
}/* */

// by using lambda Expression
/*class A extends Thread{
    public void run(){
        for(int i=1; i<=100; i++){
            System.out.println("hi");
        }
    }
}

class B extends Thread{
    public void run(){
        for(int i=1; i<=100; i++){
            System.out.println("Hello");
        }
    }
}


public class Demo{
    public static void main(String[]  args){
        A obj1 = new A(){
            public void run(){
                for(int i=0; i<=5; i++){
                    System.out.println("hi");
                }
            }
        };
        B obj2= new B();

        // System.out.println(obj1.getPriority());
        obj2.setPriority(Thread.MAX_PRIORITY);
        obj1.start();
        obj2.start();
    }
}/* */

class Counter
{
    int count;
    public synchronized void increment(){// synchronized mean --call one method at a time (t2 is workng but t1 has wait)
        count++;
    }
}
public class Demo{
    public static void main(String[] args) throws InterruptedException{
        Counter c = new Counter();
        Runnable obj1 = () ->
        {
            for(int i=1; i<=1000; i++){
                c.increment();
            }
        };

        Runnable obj2 = () ->
        {
            for(int i=1; i<=1000; i++)
            {
                c.increment();
            }
        };

        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();

        t1.join();
        t2.join();
        System.out.println(c.count);
    }
}