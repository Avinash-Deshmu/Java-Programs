import java.util.*;
public class Array16
{
 public static void main(String args[])
 {
   int a[]= new int[]{10,5,9,18,13};
   int temp,floor=0,ceil=0,i,j,no;
   Scanner sc= new Scanner(System.in);
   for(i=0;i<a.length;i++)
     {
	for(j=i+1;j<a.length;j++)
           {
            if(a[i]>a[i+1])
             {
               temp=a[i];
               a[i]=a[j];
               a[j]=temp;
              }
           }
      }
     for(i=0;i<a.length;i++)
        {
	 System.out.printf("%d\t",a[i]);
	}
        //System.out.println("Enter the number");
        //int no= sc.nextInt();
   for(no=0;no<=9;no++)
    {
     for(i=0;i<a.length;i++)
        {
          if(a[i]>no)
            {
              floor=-1;
              ceil=a[i];
               break;
	     }
           if(a[a.length-1]<no)
             {
	       ceil=-1;
                break;
              }
             if(a[i]==no)
               {
                ceil=a[i];
                 break;
                }
             if(a[i]<no && a[i+1]>no)
               {
		ceil=a[i+1];
                break;
                }
	}
       System.out.println("ceil of "+no+"---"+ceil);
      }
  }


}