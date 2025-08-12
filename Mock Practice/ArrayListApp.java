import java.util.ArrayList;
import java.util.Iterator;
public class ArrayListApp
{
 public static void main(String args[])
 {
  ArrayList<Integer> al= new ArrayList<>();
  al.add(100);
  al.add(200);
  al.add(300);
  al.add(400);
  al.add(500);
  
  Iterator<Integer> i= al.iterator();
   while(i.hasNext())
    {
     System.out.println(i.next());
    }

  
     boolean b=al.contains(200);
     if(b)
      {
       System.out.println("Value is present");
      }
   else 
     System.out.println("Value is not present");
    
  
   System.out.println(al.indexOf(200));
  
     
   al.remove(2);
 Iterator<Integer> newi= al.iterator();
   while(newi.hasNext())
    {
     System.out.println(newi.next());
    }

 
 }
}