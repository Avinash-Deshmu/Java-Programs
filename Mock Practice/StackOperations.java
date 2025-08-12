import java.util.*;
import java.util.Collection;
public class StackOperations
{
 public static void main(String args[])
 {
  Stack<Integer> stack= new Stack<>();
  stack.push(100);
  stack.push(200);
  stack.push(300);
  stack.push(400);
  for(int val:stack)
      {
	System.out.println(val);
       }
    Scanner sc= new Scanner(System.in);
  System.out.println("Enter your choice");
  System.out.println("Case 1:push data in stack "); 
  System.out.println("Case 2:pop data from stack ");
  System.out.println("Case 3:display all data from stack");
 
  int choice= sc.nextInt();

  switch(choice)
   {
    case 1:
         System.out.println("Enter the value to add");
         int no=sc.nextInt();
         stack.push(no);
           for(int val:stack)
           {
            System.out.println(val);
           }
         break;
    case 2:
          System.out.println("Enter the value to pop");
          int value=sc.nextInt();
          stack.pop();
            for(int val:stack)
           {
            System.out.println(val);
           }
	  break;
         
    case 3:
         for(int val:stack)
           {
            System.out.println(val);
           }
         break;
    default:
           System.out.println("Wrong Choice");
	   break;
   }

 }
}