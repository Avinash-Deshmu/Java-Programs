//3)WAP to enter the five element and display in ascending order ? 
import java.util.*;
public class Array3
{ 
public static void main(String args[])
{
 int a[]= new int[5];
 int temp= 0;
 Scanner sc= new Scanner(System.in);
  
    System.out.println("enter the 5 elements");
  
   for(int i=0;i<a.length;i++)
   {
    a[i]=sc.nextInt();     // array input
    }
   
   for(int i=0;i<=a.length;i++)
   {
      for (int j = i+1; j < a.length; j++) //for accending array
         {
            if(a[i]>a[j])         //for check the a[0]is greater than a[1]
             {
               temp=a[i];
               a[i]=a[j];       //swap the value 
               a[j]=temp;
              }
          }
     }
 
 System.out.println("Accending array ");
  for(int i=0;i<a.length;i++)
     {
        System.out.printf("%d\t",a[i]); //print the accending array

       }

  }
}
