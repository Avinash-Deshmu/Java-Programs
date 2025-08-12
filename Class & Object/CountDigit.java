import java.util.*;
class count
{
 Scanner sc= new Scanner(System.in);
 int n,d,count=0,rem;
 
  void setValue(int no)
  {
    n=no;
   }
   void getDigitCount()
   {
     while(n!=0)
     {
      rem=n%10;
       count++;
       n=n/10;
      }
     System.out.printf("the present no.of digits are%d\n",count);
 
    }
 }
public class CountDigit
 {
  public static void main(String args[]) 
  {	
    count c=new count();
    c.setValue(105689);
    c.getDigitCount();
   }
 }