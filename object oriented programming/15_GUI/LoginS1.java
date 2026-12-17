// We will compile in the cmd.
import javax.swing.*;
import java.awt.event.*;
/*class LoginS1
{
    public static void main(String[] args)
    {
        JFrame j1 = new JFrame("Welcome to Facebook");// For title
        j1.setSize(500, 500);
        j1.setVisible(true);//It is predefined function using for visual JFrame.
        j1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}/* */

/*class LoginS1 extends JFrame
{
    LoginS1(String s1)
    {
        super(s1);// super run parent class constructor
    }
    LoginS1()
    {

    }
    public static void main(String[] args)
    {
        LoginS1 s1 = new LoginS1("Welocme to Coding Seekho");
        s1.setVisible(true);
        s1.setSize(700, 700);
        s1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}/* */

// /*class LoginS1 extends JFrame
// {
//     LoginS1(String s1)
//     {
//         super(s1);// super run parent class of constructor
//     }
//     LoginS1()
//     {

//     }
//     void setComponents()
//     {
//         JLabel l1 = new JLabel("WELCOME");
//         JTextField t1 = new JTextField();
//         setLayout(null);
//         l1.setBounds(200, 100, 100, 30);
//         t1.setBounds(200, 200, 100, 30);
//         add(l1);
//         add(t1);
//     }
//     public static void main(String[] args)
//     {
//         LoginS1 s1 = new LoginS1("Welocme to Coding Seekho");
//         s1.setVisible(true);
//         s1.setSize(700, 700);
//         s1.setComponents();
//         s1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//     }
// }/* */

class LoginS1 extends JFrame
{
    JLabel l1,l2,l3,l4;// Instannce member variable
    JTextField t1;
    JPasswordField t2;
    JButton b1,b2;
    LoginS1(String s1)
    {
        super(s1);// super run parent class of constructor
    }
    LoginS1()
    {

    }
    void setComponents()
    {
        l1 = new JLabel("Welcome to coding seekho Institute");// obect and and the reference variable we are write in the class
        l2 = new JLabel("Username");
        l3 = new JLabel("Password");
        l4 = new JLabel();
        t1 = new JTextField();
        t2 = new JPasswordField();
        b1 = new JButton("Login");
        b2 = new JButton("Clear");
        setLayout(null);// mean ha kahi bhi kuch nhi jana chaaiye jo ma jha rakhunga vo vahi jana chaiye
        add(l1);
        add(l2);
        add(l3);
        add(l4);
        add(t1);
        add(t2);
        add(b1);
        add(b2);
        l1.setBounds(100, 50, 300, 25);
        l2.setBounds(100, 200, 100, 30);
        l3.setBounds(100, 350, 100, 30);
        l4.setBounds(100, 550, 100, 30);
        t1.setBounds(350, 200, 100, 30);
        t2.setBounds(350, 350, 100, 30);
        b1.setBounds(200, 450, 100, 30);
        b2.setBounds(400, 450, 100, 30);
        b1.addActionListener(new Log());// ActionListener means is kisi button ko dabane sa liye kya hona chaiye
        b2.addActionListener(new Clear());
    }
    public static void main(String[] args)
    {
        LoginS1 s1 = new LoginS1("Welocme to Coding Seekho");
        s1.setVisible(true);
        s1.setSize(700, 700);
        s1.setComponents();
        s1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
//we write code that ki ko sa button dabana ka bad kya hona chaiye the we write 
    class Log implements ActionListener//action listener is a interface it is not make object cannot not passed but the child object can pass
    {
        public void actionPerformed(ActionEvent e1)
        {
            String s1= t1.getText();
            String s2 = t2.getText();
            if(s1.equals("Coding") && s2.equals("Seekho"))
            {
            l4.setText("Login Successful");
            }
            else
            {
                l4.setText("Login Unsuccessful");
            }
        }
    }

        class Clear implements ActionListener//action listener is a interface it is not make object cannot not passed but the child object can pass
    {
        public void actionPerformed(ActionEvent e1)
        {
            t1.setText(" ");
            t2.setText(" ");
        }
    }

}




