import java.util.*;
class fact
{
 Scanner sc= new Scanner(System.in);
  int no,f=1,i;
   
   void Setno()
    {
     System.out.println("enter the number");
     no= sc.nextInt();
     }
    
    void Showfactorial()
    {
      for(i=1;i<=no;i++)
        {
         f=f*i;
         
	}
       System.out.printf("factorial is %d\t",f);
     }
}
public class Factorial
{
 public static void main(String args[])
  {
   fact f=new fact();
   f.Setno();
   f.Showfactorial();
   }
  
}
    