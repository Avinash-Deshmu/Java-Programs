public class pramidno
{

 public static void main(String x[])
 {
   
  for(int i=1;i<=7;i++)
    {
      int a=1;
     for(int j=1;j<=7;j++)
      {
       if(((j>=(5-i) && j<=(3+i)) && i<=4) ||((j>=(i-3) && j<=(11-i)) && i>4))
         {
           System.out.print(a);
           if(j<4)
             a++;
           else
            a--;
         }
        else
          System.out.print(" ");
     
      }
     System.out.println("");

      
     }
 }
}