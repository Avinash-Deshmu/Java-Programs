public class pattern
{

 public static void main(String x[])
 {
   
  for(int i=1;i<=4;i++)
    {
      int a=1;
     for(int j=1;j<=4;j++)
      {
       if(j<=5-i)
         {
           System.out.print(j);
           
         }
        else
          System.out.print(" ");
     
      }
     System.out.println("");

      
     }
 }
}