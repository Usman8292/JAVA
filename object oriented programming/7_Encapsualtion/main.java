class student
{
    // we do not directly excess after private
    private String name;

    private int age;

    private int roll_no;
    //get method
    public String getName()
    {
        return name;
    }

    public int getAge()
    {
        return age;
    }

    public int getRoll_no()
    {
        return roll_no;
    }

// methods for set
public void setName(String name)
{
    this.name = name;
}

public void setAge(int age)
{
    this.age = age;
}

public void setRoll_no(int roll_no)
{
    this.roll_no = roll_no;
}


}
public class main
{
    public static void main(String[] args)
    {
        student obj = new student();
        obj.setName("Usman");

        obj.setAge(19);

        obj.setRoll_no(31);
        obj.getName();
        obj.getAge();
        obj.getRoll_no();
        System.out.println(obj.getName());
        System.out.println(obj.getAge());
        System.out.println(obj.getRoll_no());
    }
}