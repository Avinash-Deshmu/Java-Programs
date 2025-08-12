import java.util.*;
public class binaryconversion
{
 public static void main(String args[])
 {
   String s1=new String("1001");
   String s2=new String("101");

    int p=0,no1=0;
    for(int i=s1.length()-1;i>=0;i--)
     {   
       no1=no1+(s1.charAt(i)-'0')*(int)(Math.pow(2,p));
       p++;
     }
      int no2=0,p2=0;
     for(int i=s2.length()-1;i>=0;i--)
     {
        no2=no2+(s2.charAt(i)-'0')*(int)(Math.pow(2,p2));
        p2++;
     }
 int add=no1+no2;
String s4=" ";
 while(add>0)
   {
      s4=s4+(add%2);
      add=add/2;  
   }
 for(int i=s4.length()-1;i>=0;i--)
   {
    System.out.print(s4.charAt(i));
   }
 }
}