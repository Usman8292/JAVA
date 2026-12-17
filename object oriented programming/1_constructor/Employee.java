// Employee class with copy constructor
class Employee
{
    String name;
    int salary;
    Employee(String n, int s)
    {
        name = n;
        salary = s;
    }
    // copy constructor
    Employee(Employee e)
    {
        name = e.name;
        salary = e.salary;
    }
    void display()
    {
        System.out.println(name+"-"+salary);

    }
    public static void main(String []args)
    {
        Employee e1 = new Employee("Usman",390000);
        Employee e2 = new Employee(e1);
        e1.display();
        e2.display();
    }
}
