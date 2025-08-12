import java.io.*;
public class creatfile
{
 public static void main(String args[]) throws IOException
{
  File f=new File("D:\\JAVA\\myfile");
 /* Boolean b=f.mkdir();  // mkdir() Method is used to create new folder on specific location
  if(f.exists())         // exists()  exists method is used to cheaek folder or file present of Not
   System.out.println("Folder is present ");
   
  else
   {
    System.out.println("Folder Not Present ");
   boolean b=f.mkdir();
    if(b)
     System.out.println("Folder Created Successfully");
     else
      System.out.println("Folder  Not Created");
    }
 */
/*
  File list[]=f.listFiles();
  for(int i=0;i<list.length;i++) // listFiles() method is used to display the list of files in folder
  {
   System.out.println(list[i]);
  }
  */
   boolean b=f.createNewFile();
   
  
 }
}