public class Array5
{
 public static void main(String args[])
  {
   int a[]= new int[]{1,5,9,13,17};
   
   
     for(int i=0;i<=a.length-1;i++)
       {
         for(int j=a[i]+1;j<a[i+1];j++)
            {
              System.out.printf("%d\t",j);
             }       

        }

  }
}
   
 