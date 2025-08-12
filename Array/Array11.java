import java.util.*;
public class Array11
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
         
      for(int i=0;i<a.length;i++)
     {
       System.out.printf("%d \t",a[i]);
      } 
       int large=a[0];
       int secondlarge=a[0];
 
       for(int i=0;i<a.length;i++)
     {
         if(large<a[i])
         {
	        large=a[i];
           if(secondlarge>large)
            {
              large=secondlarge;
              secondlarge=a[i];
             }
	  }
      } 
        System.out.printf(" the largest   element is %d \t",large);
      System.out.printf(" the  second largest element is %d \t",secondlarge);


}
}
   
            
