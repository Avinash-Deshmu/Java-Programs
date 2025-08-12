import java.util.*;
class Array
{
 int a[];
  void setArray(int p[])
  {
   a=p;
   }
}
class Sort extends Array
{
 int[] getSortedArray()
 {
  int temp;
  for(int i=0;i<a.length;i++)
   {
    for(int j=i+1;j<a.length;j++)
     {
      if(a[j]<a[i])
        {
         temp=a[j];
          a[j]=a[i];
          a[i]=temp;
         }
      }
   }
   return a;
 }
}
class max extends Array
{
 int getMax()
  {
   int max=0;
   for(int i=0;i<a.length;i++)
   {
     if(a[i]>max)
      {
       max=a[i];
      }    
    }
   return max;
  }
}
class min extends Array
{
 int getMin()
  {
   int min=a[0];
   for(int i=0;i<a.length;i++)
   {
         if(a[i]<min)
      {
       min=a[i];
      }    
    }
   return min;
  }
}
public class ArrayApp
{
 public static void main(String args[])
  {
    Scanner sc=new Scanner(System.in);
    int a[]=new int[6];
    System.out.println("enter the value of array elements");
    for(int i=0;i<a.length;i++)
      {
        a[i]=sc.nextInt();
      }
  
   Sort s=new Sort();
   s.setArray(a);
   int result[]=s.getSortedArray();
   for(int i=0;i<result.length;i++)
    {
     System.out.print(result[i]);
    } System.out.println("");

  
   max m=new max();
   m.setArray(a);
   int maxvalue=m.getMax();
   System.out.println("max value is "+maxvalue);
   System.out.println("");
   
   min m1=new min();
   m1.setArray(a);
   int minvalue=m1.getMin();
   System.out.println("minimum value is "+minvalue);
   
 }
}
