class Sum
{
 void calsum(int ...x)
 {
   int sum=0;
   for(int i=0;i<x.length;i++)
   {
    sum=sum+x[i];
    }
   System.out.println("The sum of all elements is"+sum);
  }
 }
public class SumApp5
{
 public static void main(String args[])
  {
   Sum s= new Sum();
   s.calsum(10,20, 30,40);
   
   }
}