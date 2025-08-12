import java.util.*;
public class addelement
{
 public static void main(String args[])throws Exception
 {
  ArrayList al=new ArrayList();
  al.add(100);
  al.add("avinash");
  al.add(40000);
  al.add("pune");
  
   Iterator i=al.iterator();
   while(i.hasNext())
   {
     Object obj= i.next();
      System.out.println(obj);
   }
 int count=al.size();
System.out.println(count);

boolean b= al.isEmpty();
System.out.println(b);

boolean c=al.contains(100);
System.out.println(c);
 boolean k=al.remove("avinash");
 System.out.println(k);

 System.out.println("After removing element");

boolean a

}
}

