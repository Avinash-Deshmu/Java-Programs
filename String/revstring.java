import java.util.*;
public class revstring
{
 public static void main(String args[])
  {
     String s1= new String();
    Scanner sc= new Scanner(System.in);
    System.out.println("Enter the string");
    String s=sc.nextLine();
 
    System.out.println(s);
    for(int i=s.length()-1;i>=0;i--)
      {
        char c=s.charAt(i);
         s1=s1+c;
      }
      System.out.println(s1);
     
   }
}
