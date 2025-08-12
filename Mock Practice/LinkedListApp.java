import java.util.*;
import java.util.LinkedList;
import java.util.Iterator;
public class LinkedListApp
{
 public static void main(String args[])
 {
     LinkedList<Integer> ll= new LinkedList<>();
     ll.add(100);
     ll.add(200);
     ll.add(300);
     ll.add(400);
     ll.add(500);
  
   Iterator<Integer> i= ll.iterator();
   while(i.hasNext())
      {
	System.out.println(i.next());
	}
    
  Scanner sc= new Scanner(System.in);
  System.out.println("Enter your choice");
  System.out.println("Case 1: add Node at first"); 
  System.out.println("Case 2: add Node at last");
  System.out.println("Case 3: remove node from firs");
  System.out.println("Case 4: remove node from last");
  System.out.println("Case 5: view all data from linked list");
  int choice= sc.nextInt();
  switch(choice)
    {
     case 1:
           System.out.println("Enter the index and node value");
           int index= sc.nextInt();
           int node=sc.nextInt();
           ll.add(index,node);
 
           if(ll.indexOf(node)==index)
            {
             System.out.println("Element Added Successfully");
            }
            else
            {
             System.out.println("Operation Faild");
            }
           for(int value:ll)
             {
		System.out.println(value);
             }

          break;
       
     case 2:
          System.out.println("Enter the Element");
          int last=sc.nextInt();
          ll.addLast(last);
          System.out.println("Element added at last");
          for(int value:ll)
            {
             System.out.println(value);
            }
          break;
     case 3:
            ll.removeFirst();
          System.out.println("After removed first element");
           for(int value:ll)
            {
             System.out.println(value);
            }
           
          break;
     case 4:
          ll.removeLast();
          System.out.println("After removed first element");
           for(int value:ll)
            {
             System.out.println(value);
            }
          break;
     case 5:
          for(int value:ll)
            {
             System.out.println(value);
            }
          break;
     default:
            System.out.println("Wrong Choice");
            break;
 
	    
    }
 }
}