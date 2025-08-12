import java.util.*;
public class Arrayd10
{
 public static void main(String args[])
  {
   int a[]=new int[5];
   int i,k,count=0,dElement;
     Scanner sc= new Scanner(System.in);
     System.out.println("Enter the 5 elements");
      for(i=0;i<a.length;i++)
      {
       a[i]=sc.nextInt();
      }
  
      System.out.println("Enter the dElements");
       dElement=sc.nextInt();
        for(i=0;i<a.length-count;i++)
         {
           if(a[i]==dElement)
             {
               count++;
                 for(k=i;k<a.length-1;k++)
                  {
                   a[k]=a[k+1]; // copy the value of next index in present index
                  }
               i--;  //this is for cheak the values of index -1 value
             }
           }
       for(i=0;i<a.length-count;i++)
         {
         System.out.printf("%d\t",a[i]);   
         }
  }
}