import java.util.*;
public class palindrom
{
 public static void main(String args[])
 {
     String b= new String();
    Scanner sc= new Scanner(System.in );
     System.out.println("enter the the string");
     String a=sc.nextLine();
 
      for(int i=a.length()-1;i>=0;i--)
       {
        char c=a.charAt(i);
        b=b+c;
       }
       System.out.println(b);


      int result=a.compareTo(b);
      if(result==0)
        System.out.println("String is Palindrom");
      else
        System.out.println("String is Not a Palindrom");


  }
