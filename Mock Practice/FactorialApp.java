import java.util.*;
class fact
{
  int no,factorial=1;
  void setVal()
 {
  Scanner sc= new Scanner(System.in);
  System.out.println("Enter the no");
   no= sc.nextInt();
  }
  void showFactorial()
  {
   for(int i=1;i<=no;i++)
    {
      factorial=factorial*i;
    }
    System.out.println(factorial);
  }
 
}
public class FactorialApp
{
 public static void main(String args[])
  {
   fact f=new fact();
   f.setVal();
   f.showFactorial();
  }
}