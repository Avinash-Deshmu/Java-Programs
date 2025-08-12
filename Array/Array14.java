import java.util.*;
public class Array14
{
 public static void main(String args[])
 {
   int a[]= new int[10];
   Scanner sc= new Scanner(System.in);
    int i,j;
     System.out.println("Enter the 11 Arry element");
    for(i=0;i<a.length;i++)
     {
       a[i]=sc.nextInt();
      }System.out.println("");
       
      System.out.println("Enter rotate array from position ");
       int p=sc.nextInt();
       System.out.println("after posion of");
        for(i=p;i<a.length;i++)
        {
         System.out.printf("%d\t",a[i]);
	 }
         
         
     
  }
}
