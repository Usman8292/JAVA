// question based on constructor
// Write a program to create a class student with a default constructor that prints "student objct created"

/*class student
{
    String name;
    int age;
    int percentage = 45;
    // default constructor
    void run()
    {
        System.out.println("run method is executed");
    }
    student()
    {
        name = "Unknown";
        age = 18;
    }
    void display()
    {
        System.out.println("Name:" + name);
        System.out.println("Age:" + age);
        System.out.println("percentage:" + percentage);
    }
    public static void main(String []args)
    {
        student s1 = new student();
        s1.run();
        student s = new student();
        s.display();
    }
}/* */



class student
{
    int id;
    String name;

    student(int i, String n)
    {
        id = i;      // no this needed
        name = n;
    }

    void display()
    {
        System.out.println(id + " " + name);
    }
}

public class Main
{
    public static void main(String args[])
    {
        student s1 = new student(111, "Joseph");
        student s2 = new student(222, "Sonali");

        s1.display();
        s2.display();
    }
}