import java.util.*;
public class Array8
{
 public static void main(String args[])
 {
  Scanner sc= new Scanner(System.in);
   int a[]=new int[3];
   int b[]=new int[3];
    int c[]=new int[a.length+b.length];
    int i;
  System.out.println("Enter the 3  element of first array");
  for( i=0;i<a.length;i++)
   {
    a[i]= sc.nextInt();
    }
    System.out.println("Enter the 3  element of second array");
  for( i=0;i<a.length;i++)
   {
    b[i]= sc.nextInt();
    }

    int k=0;
    for(i=0;i<a.length;i++)
   {
       c[k]=a[i];
       k++;
   }
   for(i=0;i<b.length;i++)
   {
       c[k]=b[i];
       k++;
   }

    
      for( i=0;i<c.length;i++)
   {
    System.out.printf("%d\t",c[i]);
    }
  }
}
