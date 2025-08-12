import java.util.*;
public class Array2
{
 public static void main(String x[])
 {
    
    int a[]=new int[5];

   Scanner sc= new Scanner(System.in);
   System.out.println("Enter the 5 element in array");
     
    for(int i=0;i<a.length;i++)
     {
      a[i]=sc.nextInt();
     }
      
     int small=a[0];  
      for(int i=0;i<a.length;i++)
     {
       if(small>a[i])
        {
          small=a[i];

         } 
     } System.out.printf("the smallest no is%d \t",small);
     

    int large=a[0];  

   for(int i=0;i<a.length;i++)
     {
       if(large<a[i])
        {
          large=a[i];

         } 
     } System.out.printf("the largest no is%d \t",large);


   }
 }
