import java.util.*;
public class Array23
{
public static void main(String args[])
 {
    int a[]=new int[6];
     int i,j,count=0;
   Scanner sc= new Scanner(System.in);
    System.out.println("Enter the 6 element");
    
    for( i=0;i<a.length;i++)
    {
	a[i]=sc.nextInt();
	
      }

     for( i=0;i<a.length-count;i++)
     {
         if(a[i]==0)
           {
             count++;
             for(j=i;j<a.length-1;j++)
              {
                a[j]=a[j+1];
              }
             i--;
	    }
        }
       
         for(i=0;i<a.length;i++)
   	  {
	   System.out.printf("%d\t",a[i]);
      	  }
   }
}

