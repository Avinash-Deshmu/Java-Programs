import java.util.*;
class Reverse
 {     
	Reverse(int[] no)
        {
          for(int i=no.length-1;i>=0;i--)
            {
		System.out.printf("%d\t",no[i]);
	    }
  
        }
        Reverse(String s)
         {
          for(int i=s.length()-1;i>=0;i--)
           {
            System.out.print(s.charAt(i));
           }
         }
 }
public class CustReverseApp
{
 public static void main(String args[])
 {
   int no[]=new int[]{10,20,30,40,50};
    String s="Avinash";
  Reverse r=new Reverse(s);
 }
}