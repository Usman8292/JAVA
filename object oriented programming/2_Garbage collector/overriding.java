class bank
{
    public void RateOfInterest()
    {
        System.out.println("Generally rate of interest is 5%");
    }
}

class SBI extends bank
{
    public void RateOfInterest()
    {
        System.out.println("Rate of interest of SBI is 6.5%");
    }
    class PNB extends bank{
        public void RateOfINterest()
        {
            System.out.println("Rate of interest for PNB is 6%");
        }
    }
}

class Main{
    public static void main(String[] args)
    {
        bank obj = new bank();
        SBI obj1 = new SBI();
        PNB obj2 = new PNB();
        obj1.RateOfInterest();
        obj2.RateOfInterest();
    }
}