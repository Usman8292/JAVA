// polymorphism based on method overloading
/*class overloadingDemo
{
    void sum(int a, int b)
    {
        System.out.println(a+b);
    }

    void sum(int a, int b, int c)
    {
        System.out.println(a+b+c);
    }

    void sum(String a, String b)
    {
        System.out.println(a+b);
    }

}

class Main{
    public static void main(String[] args)
    {
        overloadingDemo obj = new overloadingDemo();
        obj.sum(4, 5);
        obj.sum(5,7,8);
        obj.sum("Indian\t", "programmer");
    }
}/* */

// --polymorphism based on method overiding
class Bank
{
    // overide
    void RateOfInterest()
    {
        System.out.println("Rate of interest of Bank is 5%");
    }
}

class SBI extends Bank
{
    // overide
    void RateOfInterest()
    {
        System.out.println("Rate of interest of SBI is 6%");
    }
}

class PNB extends Bank
{
    // overide
    void RateOfInterest()
    {
        System.out.println("Rate of interest of PNB is 7%");
    }
}



class Main{
    public static void main(String[] args)
    {
        Bank obj = new Bank();
        PNB obj1 = new PNB();
        SBI obj2 = new SBI();
        obj.RateOfInterest();
        obj1.RateOfInterest();
        obj2.RateOfInterest();

    }
}
