import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
public class demo{

 public static void main(String args[])
{
   HashMap<Integer,String> hm=new HashMap<>();
   hm.put(1,"Aviansh");
   hm.put(2,"Sainath");
   hm.put(3,"Vishal");
   hm.put(5,"manoj");
   hm.put(4,"mudrula"); 
  //System.out.println(hm);
  Set<Map.Entry<Integer,String>> set= hm.entrySet();
   for (Map.Entry<Integer, String> m : set) {
            System.out.println(m.getKey() + " ---> " + m.getValue());
   }
  
  System.out.println(hm.get(5));
   hm.remove(4);

  System.out.println("After removing the element ");
   for (Map.Entry<Integer, String> m : set) {
            System.out.println(m.getKey() + " ---> " + m.getValue());
   }

  hm.put(3,"chutiya");

  System.out.println("After updating the 3rd element ");
   for (Map.Entry<Integer, String> m : set) {
            System.out.println(m.getKey() + " ---> " + m.getValue());
   }

 if(hm.containsKey(2))
{
  System.out.println("key 2---->"+hm.get(2));
}
else
  System.out.println("Key is not found");

}
}