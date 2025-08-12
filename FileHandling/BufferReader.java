import java.io.*;
public class BufferReader
{
 public static void main(String args[]) throws Exception
 {
   try{
    File f= new File("D:\\HTML Practical\\Second\\newReader");
   FileReader fr= new FileReader(f);
   BufferedReader br= new BufferedReader(fr);
   String s;
   while((s=br.readLine())!=null)
   {
     System.out.println(s);
     Thread.sleep(2000);
   }

 br.close();
 }
 catch(IOException e)
  {
    System.out.println("Error is"+e.getMessage());
   }
 }
}
