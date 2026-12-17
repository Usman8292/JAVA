// class Nokia1
// {
//     int x,y;
//     void f1()
//     {
//         System.out.println("child function 1 executed");
//     }
    
//     void f2()
//     {
//          System.out.println("child function 1 executed");
//     }
    
// }
// class Nokia2 extends Nokia1
// {
//     int z;
//     void f3()
//     {
//         System.out.println("child function 1 executed");
//     }
// }

// class inherit
// {
//     public static void main(String []args)
//     {
//         Nokia2 n1 = new Nokia2();
//         n1.f1();
//         n1.f2();
//         n1.f3();
//     }
// }

// --------------------------------------------


// ----------------------------------




// inheritance using constructor
// class Nokia1{
//     int x, y;
//     Nokia1()
//     {
//         System.out.println("parents constructor executed");
//     }
//     void f1()
// {
//     System.out.println("child finction 1 is executed");
// }
// void f2()
// {
//     System.out.println("child function 1 executed");
// }
// }

// class Nokia2 extends Nokia1
// {
//     int z;
//     void f3()
//     {
//         System.out.println("child function 1 is executed");
//     }
//     Nokia2()
//     {
//         System.out.println("child constructor is executed");
//     }
// }

// class inherit{
//     public static void main(String []args)
//     {
//         Nokia2 n1 = new Nokia2();
//     }
// }


// object dene ka just after contructor chalega chai kuch bhi ho
// ------------------------------------------

// if we give super

// class Nokia1{
//     private int x, y;

//     Nokia1(int p, int q)
//     {
//         x=p; y=q;
//         System.out.println("parents constructor executed");
//     }
//     void f1()
// {
//     System.out.println("child finction 1 is executed");
// }
// void f2()
// {
//     System.out.println("child function 1 executed");
// }
// }

// class Nokia2 extends Nokia1
// {
//     int z;
//     void f3()
//     {
//         System.out.println("child function 1 is executed");
//     }
//     Nokia2()
//     {
//         super(6,7);
//         // we write super and give arguments
//         System.out.println("child constructor is executed");
//     }
// }

// class inherit{
//     public static void main(String []args)
//     {
//         Nokia2 n1 = new Nokia2();
//     }
// }

// ---------------------------------what is super
// call the constructor of a super class(class nokia 1) 


