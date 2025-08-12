import java.util.*;
public class Array9
{
 public static void main(String args[])
  {
    int a[]=new int[5];
   Scanner sc= new Scanner(System.in);
   System.out.println("Enter the 5 array element");
    
   for(int i=0;i<a.length;i++)
   {
    a[i]= sc.nextInt();
    }
  System.out.println("Original Array");
    for(int i=0;i<a.length;i++)
   {
  System.out.printf("%d\t",a[i]);
    } System.out.println("");

   
 System.out.println("Even element");
    for(int i=0;i<a.length;i++)
   {
     if(a[i]%2==0)
        {
        System.out.printf("%d\t",a[i]);
        }
    } System.out.println("");

 System.out.println("odd element");
    for(int i=0;i<a.length;i++)
   {
    if(a[i]%2!=0)
        {
        System.out.printf("%d\t",a[i]);
        }
    }
  }
}
