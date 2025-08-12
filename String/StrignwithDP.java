import java.util.*;
interface StringTemplate
{
 String s=new String();
 void setString(String s);
 void getresult();
}
class Extractdigit implements StringTemplate
{
 int sum=0;
 String s;
 String d= new String();
 
  public void setString(String s)
 {
   this.s=s;
 }
 public void getresult()
 {
   for(int i=0;i<s.length();i++)
     {
       char ch=s.charAt(i);
      if(Character.isDigit(ch))
      {
        d=d+ch; 
        sum=sum+Character.getNumericValue(ch);
      } 
     }
    System.out.println(d);
    System.out.println("sum of digit is"+sum);
    
  }
}
class countovel implements StringTemplate
{
  String a
}
public class StrignwithDP
{
 public static void main(String args[])
 {
   String s="ab1v2g3e6";
   Extractdigit e=new Extractdigit();
   e.setString(s);
   e.getresult();
 }
}