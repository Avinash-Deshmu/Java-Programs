import java.util.*;
import java.io.*;
public class readerApp
{
 public static void main(String args[])throws Exception
 {
 /*  FileWriter fw=new FileWriter("D:\\HTML Practical\\Reader",true); 
   BufferedWriter bw=new BufferedWriter(fw);
   
  Scanner sc= new Scanner(System.in);
  System.out.println("enter the data");
  String s=sc.nextLine();
  bw.write(s);
  bw.newLine();
 bw.close();
 fw.close();
  System.out.println("data added successfully");

 */
 
   

  
 FileReader  fr= new FileReader("D:\\HTML Practical\\Reader");
 int data;
 while((data=fr.read())!=-1)
 {
  System.out.print((char)data);
 }
// System.out.println(data);

 }
}