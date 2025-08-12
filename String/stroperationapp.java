import java.util.*;
class operation
{
  void stringOperation(String s)
  {
   char c[]=s.toCharArray();// Convert to character array
   Arrays.sort(c);   
    // Convert back to string
     String sortedStr = new String(c);

  System.out.println(sortedStr);
  }
}
public class stroperationapp
{
 public static void main(String args[])
 {
  String s="ab4c8vn";
  operation o=new operation();
  o.stringOperation(s);
  
 }
}