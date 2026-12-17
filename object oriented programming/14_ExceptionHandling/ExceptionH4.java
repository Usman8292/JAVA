// {
//     public static void main(String[] args) throws IOException, ClassNotFoundException
//     {
//         System.out.println("A");
//         throw new IOException();
//         //System.out.println("B");// It is not print because it is unreacheable state
//     }
// }

// we use try and catch excepion for handle this program

// class ExceptionH4
// {
//     public static void main(String[] args) throws IOException, ClassNotFoundException
//     {
//         System.out.println("A");
//         try{
//             throw new IOException("printer not found");
//         }
//         catch(IOException e1)
//         {
//             System.out.println(e1.getMessage());
//         } 
//     }
// }
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class ExceptionH4{
    public static void main(String[] args) throws IOException{
        System.out.println("Enter a number");
        //int num = System.in.read();  this is give the ASCII value

        InputStreamReader in = new  InputStreamReader(System.in);//  it is a good practice to take user input
        BufferedReader bf = new BufferedReader(in);

        int num = Integer.parseInt(bf.readLine());
        System.out.println(num);

        bf.close();
    }
}