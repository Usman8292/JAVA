// real life example : bank account using constructor
// program : deposit , withdraw, display
class Bank
{
    int accNo;
    String name;
    double balance;

    Bank(int a, String n, double b)
    {
        accNo = a;
        name = n;
        balance = b;
    }
    void deposit(double amt)
    {
        balance+=amt;
    }
    void withdraw(double amt)
    {
        if(amt<=balance)
            balance -=amt;
        else
            System.out.println("insufficient balance");
    }

    void display()
    {
        System.out.println("Account No:" +accNo);
        System.out.println("Name:" +name);
        System.out.println("Balance:" +balance);
    }
    public static void main(String []args)
    {
        Bank b= new Bank(101, "Usman", 654980);
        b.deposit(1500);
        b.withdraw(20000);
        b.display();
    }
}

