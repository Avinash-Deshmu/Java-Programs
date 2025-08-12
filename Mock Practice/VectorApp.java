import java.util.*;
public class VectorApp
{
  public static void main(String args[])
   {
     Vector<Integer> v= new Vector<>();
     v.add(100);
     v.add(200);
     v.add(300);
     v.add(400);
     v.add(500);

     System.out.println("Vector using Enumeration");
     Enumeration<Integer> En= v.elements();
     while(En.hasMoreElements())
       {
        System.out.print("\t"+En.nextElement());
       }System.out.println();


     System.out.println("Vector using Iterator");
     Iterator<Integer> it= v.iterator();
     while(it.hasNext())
       {
        System.out.print("\t"+it.next());
       }System.out.println();
	
     System.out.println("Vector using For each loop");   
     for(int value:v)
       {
        System.out.print("\t"+value);
       }System.out.println();
    
     
     System.out.println("Vector using List Iterator");
     ListIterator<Integer> LI= v.listIterator();
     while(LI.hasNext())
       {
        System.out.print("\t "+LI.next());
       }
   }
}
	