import java.util.*;
public class MapObjectStoreApp
{
 public static void main(String args[])
 {
   LinkedHashMap<String, List<ArrayList<Object>>> LHmap = new LinkedHashMap<>();
  ArrayList<Object> al= new ArrayList<>();
   al.add(1);
   al.add("C");
   al.add(200);
   al.add("Kanetkar");

  ArrayList<Object> al1= new ArrayList<>();
   al1.add(4);
   al1.add("asdf");
   al1.add(5000);
   al1.add("Kanetkar");
  
  
  List<ArrayList<Object>> Pobject=new ArrayList<>();
  Pobject.add(al);
  Pobject.add(al1);

   
   ArrayList<Object> al2= new ArrayList<>();
   al2.add(1);
   al2.add("Bhagwat");
   al2.add(1000);
   al2.add("Veda Vyasa");

  ArrayList<Object> al3= new ArrayList<>();
   al3.add(2);
   al3.add("Geeta");
   al3.add(8000);
   al3.add("Veda Vyasa");

  List<ArrayList<Object>>  Sobject=new ArrayList<>();
  Sobject.add(al2);
  Sobject.add(al3);

   LHmap.put("Programming",Pobject);
   LHmap.put("Spiritual",Sobject);
 
 for(Map.Entry<String, List<ArrayList<Object>>> m : LHmap.entrySet())
 {
  System.out.println(m.getKey()+" ");
  for(ArrayList<Object> entry : m.getValue())
  {
    System.out.println(" "+entry);
   }
 }
  
   
 }
}