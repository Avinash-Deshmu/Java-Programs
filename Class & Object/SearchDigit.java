import java.util.*;
class Digit
{
  boolean flag=false;
 Scanner sc= new Scanner(System.in);
 int no,sdigit,rem=0;
  void setNum(int n)
   {
      no=n;
   }
   boolean isPresent(int sdigit)
   {
     while(no!=0)
       {
            rem=no%10;
	    no= no/10;
                 if(rem==sdigit)
                   {
                      flag=true;
                      break;
	           }
	}
      return flag;
    }
 }
public class SearchDigit
{
 public static void main(String args[])
  {
      Digit d=new Digit();
      d.setNum(158469);
      d.isPresent(0);
   if(d.isPresent(0))
     {
      System.out.println("the sdigit is present in number");
	}
       else
         System.out.println("the sdigit is Not present in number");

   
    
  }
}
   