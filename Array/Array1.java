import java.util.*;
public class Array1
{
 public static void main(String x[])
 {
  int a[]=new int[5];
   Scanner sc= new Scanner(System.in);
   System.out.print("enter the 5 element in arry");
 
for(int i=0;i<a.length;i++) 
{
  a[i]=sc.nextInt();
}  

 for(int i=0;i<a.length;i++)
  {
      System.out.printf("%d\t",a[i]);

       }
  }
}