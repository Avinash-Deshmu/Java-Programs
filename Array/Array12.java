import java.util.*;
class Array12
{
 public static void main(String args[])
  {
   int a[]=new int[]{6,8,4,-5,7,9};
   int i,j,sum;
    Scanner sc= new Scanner(System.in);

    for(i=0;i<a.length;i++)
      {
        System.out.print(a[i]);
       }System.out.println("");
     System.out.println("Enter the value of  sum");
     sum=sc.nextInt();

System.out.println("the pairs with above sum  is ");

      for(i=0;i<a.length;i++)
       {
       for(j=0;j<a.length;j++)
         {
          
          if(a[i]+a[j]==sum)
            {
             System.out.println(a[i]+" "+a[j]);
            }
         }
        }
   }
}
