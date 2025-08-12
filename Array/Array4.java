//4) WAP to insert the element on specified position in array  ?
import java.util.*;
public class Array4

{
 public static void main(String x[])
 {
    Scanner sc=new Scanner(System.in);
    int a[]=new int[6];
     System.out.println("Enter the 5 elements");
      for(int i=0;i<a.length-1;i++)
       {
	a[i]= sc.nextInt();
       }
       System.out.println("Enter the position ");
       int p= sc.nextInt();
       System.out.println("Enter the value ");
       int value = sc.nextInt();

    
    int i=0;
    
      getposition(a,p,value,i);
  }
   
   public static void getposition(int a[], int p,int value,int i)
     {

      for( i=a.length-1; i>=p;i--)
        {
            
          a[i]=a[i-1];

         }
          a[p-1]=value;
        
        for(i=0;i<a.length;i++)
         {
          System.out.printf("%d\t",a[i]);
         }
        


     }
}