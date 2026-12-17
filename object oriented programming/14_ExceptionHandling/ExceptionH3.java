// Throw -- any class of exception for throw the object we use throw exception
class ExceptionH3
{
    public static void main(String[] args)
    {
        int cb = 10000;
        int wb = 4000;
        // note :Try and catch is more than fast if and else 

        try{
            if(cb < wb)
            {
                //we are taking throw because java do not bussiness logic(and java dont no that is excepton or not)
                throw new ArithmeticException("Insufficient BallenceErith");
            }
        cb = cb - wb;
        System.out.println("Transaction Successfull");
        System.out.println("Current balance is: " + cb);

        }
        catch(ArithmeticException e1)
        {
            System.out.println(e1.getMessage());
            System.out.println("current Balance is :" +cb);
        }
    }
}
