import java.util.*;
import java.io.*;
public class reader2
{
 public static void main(String args[])throws Exception
 {
  Scanner sc= new Scanner(System.in);
  File f= new File("D:\\HTML Practical\\Second\\newReader");
  FileReader fr=new FileReader(f);

  
  char ch[]=new char[(int)f.length()];
 int len=fr.read(ch);
for(int i=0;i<ch.length;i++)
 {
  System.out.printf("%c",ch[i]);
 }
 
 }
}