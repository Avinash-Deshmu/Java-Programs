import java.util.*;
import java.io.*;
public class myApp
{
 public static void main(String args[])throws Exception
 {
  FileWriter fw=new FileWriter("D:\\JAVA\\myfile");
 // BufferWriter bw= new BufferWriter(fw);
  //Scanner sc= new Scanner(System.in);
 // String s=sc.nextLine();
   //bw.write(s);
  // bw.close();
   fw.write("this is my last attempt");
   fw.close();
 System.out.println("Data added Successfully");
 }
}