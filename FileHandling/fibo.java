public class fibo
{
 public static void main(String x[])
 {
    int a=1,b=2,c=0;
    int i=1;
    while(i<=10)
     {
      c=a+b;
      a=b;
      b=c;
      System.out.println(a);
      i++;

     }
  
   
    
 }
}