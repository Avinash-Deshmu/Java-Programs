public class pattern1
{
 public static void main(String x[])
 {
  
  for(int i=1;i<=4;i++)
   {
     int a=1;
     boolean flag=true;
    for(int j=1;j<=7;j++)
     {
       
      if(j>=5-i && j<=3+i)
      {
         if(flag)
           {
            flag=false;
            System.out.print(a);
            if(j<4)
               a++;
            else
              a--;
          }
         else
        {
            System.out.print(" ");
            flag=true;
            if(j<4)
               a++;
            else
              a--;
         }
       }
     else
        {
            System.out.print(" ");
         }
      
     }
     System.out.println(""); 
   }
   
 }
}