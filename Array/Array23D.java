import java.util.*;
public class Array23D
{
 public static void main(String args[])
  {
   Scanner sc= new Scanner(System.in);
   int a[]= new int[7];
    System.out.println("Enter the 7 array element");
    
     for(int i=0;i<a.length;i++)
	{
	  a[i]=sc.nextInt();
	} 
        System.out.println("original array");
        for(int i=0;i<a.length;i++)
	{
	  System.out.print(a[i]);
	 }

      

   
   }

 }