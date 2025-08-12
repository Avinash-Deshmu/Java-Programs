import java.util.Collection;
public class TreeMapApp 
{
 public static void main(String args[])
 {
   LinkedHashMap LHmap= new LinkedHashMap();
   ArrayList<Object> al= new ArrayList<>();
   al.add(1);
   al.add("C");
   al.add(200);
   al.add("Kanetkar");
   
   ArrayList<Object> al1= new ArrayList<>();
   al.add(1);
   al.add("Bhagwat");
   al.add(1000);
   al.add("Veda Vyasa");
   
   LHmap.put("Programming",al);
   LHmap.put("Spiritual",al1);
   
 }
}