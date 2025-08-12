class sum
{
   int sum=0;
   void  calSum(int ...x)
    {
     for(int i=0;i<x.length;i++)
       {
        sum=sum+x[i];
       }
      System.out.println("sum of all elements is "+sum);
    } 
 }
 public class SumApp5
{
 public static void main(String args[])
  {
   sum s=new sum();
   s.calSum(10,20,30);
  }
}