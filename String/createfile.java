import java.io.*;
public class creatfile
{
 public static void main(String args[])
{
  File f=new File("C:\\Users\\deshm\\OneDrive\\Desktop\\javap\\String");
  Boolean b=f.mkdir();
  if(b)
   System.out.println("Folder Created Successfully");
   
  else
   System.out.println("Folder Not Created");

 }
}