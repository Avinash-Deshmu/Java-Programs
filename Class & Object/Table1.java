import java.util.*;
class Table
{
 Scanner sc= new Scanner(System.in);
 int n,i;
 
  void setnum()
   {
     System.out.println("Enter the number");
     n=sc.nextInt();
    
     }
     
     void printTable()
      {
        for(i=1;i<=10;i++)
          {
            System.out.printf("%d\n",n*i);
	   }
	}
    
  }
 
public class table1
{
 public static void main(String args[])
  {
   Table t=new Table();
    t.setnum();
    t.printTable();
  }
}