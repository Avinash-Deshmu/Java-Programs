import java.util.*;
public class specific
{
 public static void main(String args[])
 {
  Scanner sc=new Scanner(System.in);
  int a[]=new int[6];
  System.out.println("enter the 5 elements in array");
  for(int i=0;i<a.length-1;i++)
  {
   a[i]=sc.nextInt();
  }
  for(int i=0;i<a.length-1;i++)
  {
   System.out.print("\t"+a[i]);
  }
  System.out.println("Enter the position");
  int p=sc.nextInt();
  System.out.println("enter the number ");
  int no=sc.nextInt();
  
  for(int i=a.length-1;i>=p;i--)
   {
    
    a[i]=a[i-1];
     
   }
  a[p-1]=no;
    for(int i=0;i<a.length;i++)
  {
   System.out.print("\t"+a[i]);
  }

 }
}