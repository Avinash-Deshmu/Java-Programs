import java.util.*;
public class TreeMapApp 
{
 public static void main(String args[])
 {
   LinkedHashMap<String, ArrayList<Object>> LHmap = new LinkedHashMap<>();
  ArrayList<Object> al1= new ArrayList<>();
   al1.add(1);
   al1.add("C");
   al1.add(200);
   al1.add("Kanetkar");

 
   
   ArrayList<Object> al2= new ArrayList<>();
   al2.add(1);
   al2.add("Bhagwat");
   al2.add(1000);
   al2.add("Veda Vyasa");
   


   LHmap.put("Programming",al1);
   LHmap.put("Spiritual",al2);
 
 for(Map.Entry<String, ArrayList<Object>> m : LHmap.entrySet())
 {
  System.out.println(m.getKey()+" "+m.getValue());
 }
  
   
 }
}