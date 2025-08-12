import java.util.*;
public class oddlyEven29
{
 public static void main(String args[])
 {
   int a[]=new int[]{4,5,6,7};
    int i;
    for(i=0;i<a.length;i++)
      {
        System.out.printf("%d\t",a[i]);
	}

     int oddsum=0;
     int evensum=0;
     int result=0;
       for(i=0;i<a.length;i++)
          {
            if(i%2==0)
              evensum=evensum+a[i];
             else
               oddsum=oddsum+a[i];
        
	   }
            result=Math.abs(evensum-oddsum);
          System.out.printf("differece is%d",result);
  }
}