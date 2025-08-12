//7) WAP to enter the 10 element array and print the occurrence of every element ? 
import java.util.*;
public class Array7p
{
 public static void main(String args[])
 {
  int a[]= new int[10];
  int i,count,j,temp;
   Scanner sc= new Scanner(System.in);
    System.out.println("Enter the l0 elment");
    for(i=0;i<a.length;i++)
      {
       a[i]=sc.nextInt();	//read the input
      }
    
   for( i=0;i<a.length;i++)
     {
      for(j=i+1;j<a.length;j++)
       {
          if(a[i]>a[j])
           {			// sorting the array
              temp=a[i];     
              a[i]=a[j];
              a[j]=temp;
            }
	}
      }
count=1;
for(i=0;i<a.length;i++)
  {
     if(i==a.length-1) //for last positon value
       {
	       System.out.println(a[i]+"---"+count+"times"); 
        }
      else if(a[i]==a[i+1])
       {
         count++;
        }
       else
        {
          System.out.println(a[i]+"---"+count+"times");
           count=1;
	      }
 
    }
}
}