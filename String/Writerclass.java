import java.io.*;
import java.util.*;
public class Writerclass
{ 
 public static void main(String n[]) throws Exception
 {
  FileWriter fw= new FileWriter("D:\\JAVA\\myfile");
 Scanner sc= new Scanner(System.in);
 System.out.println("Enter the  name and age");
 String ch=sc.nextLine();

   
  fw.write(ch);
  //fw.write(" this is my string 127");
  fw.close();  
}
}