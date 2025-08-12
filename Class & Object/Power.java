import java.util.*;
class pow
{
 Scanner sc= new Scanner(System.in);
 int no,pow,i;
  void Setval()
   {
     System.out.println("enter the base and index");
      no=sc.nextInt();
      System.out.println("enter the base and index");

       pow=sc.nextInt();
	} 
    
    void Getpower()
     {
      int result=no;
      for(i=1;i<pow;i++)
       {
         result=result*no;
	}
       System.out.printf("power is %d\t ",result);
      }
    
 }
public class Power
{
 public static void main(String args[])
  {
   pow p= new pow();
   p.Setval();
   p.Getpower();
   }
}
