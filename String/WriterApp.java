import java.io.*;
import java.util.*;
public class WriterApp
{  public static void main(String x[])throws Exception
   {           Writer fw = new FileWriter("D:\\JAVA\\myfile",true);
	   BufferedWriter bw = new BufferedWriter(fw);
	   String data;
	   Scanner xyz  = new Scanner(System.in);
	   System.out.println("enter data in file");
	   data=xyz.nextLine();
	     bw.write(data);
	     bw.newLine();
                   bw.close();	 
	     fw.close();
	   System.out.println("Data Save Success.....");
	   
   }
}
