import java.util.*;
public class Array6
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
         
       System.out.println("Original array elements");
      for(int i=0;i<a.length;i++)
     {
       System.out.printf("%d \t",a[i]);
      } 
            
     System.out.println("");
     System.out.println("reverse array");
        for( int i=a.length-1;i>=0;i--)
     {
       System.out.printf("%d \t",a[i]);
      } 

}
}
