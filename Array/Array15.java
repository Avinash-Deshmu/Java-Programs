import java.util.*;
public class Array15
{
 public static void main(String args[])
   {
     Scanner sc= new Scanner(System.in);
     int a[]= new int[]{10,5,9,18,13};
     int temp,floor=0;
      for(int i=0;i<a.length;i++)
        {
         for(int j=i+1;j<a.length;j++)
           {
            if(a[i]>a[j])
             {
              temp=a[i];
               a[i]=a[j];
               a[j]=temp;
               }
            }
         }
         for(int i=0;i<a.length;i++)
          {
           System.out.printf("%d\t",a[i]);
           }
         System.out.println("enter the number");
          int no=sc.nextInt();
          for(int i=0;i<a.length;i++)
           {
	     if(a[i]>no)
                {
                  floor=-1;
		  break;
                 }
	     if(a[a.length-1]<no)
                {
                  floor=a[a.length-1];
		  break;
                 }
	     if(a[i]==no)
                {
                  floor=a[i];
		  break;
                 }
	     if(a[i]<no && a[i+1]>no)
                {
                  floor=a[i];
		  break;
                 }
	   }  
         System.out.printf("The floor of given no is %d",floor);     
    }
 }