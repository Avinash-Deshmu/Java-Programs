import java.util.*;
class table
{
  int no,table=0;
  void setVal()
 {
  Scanner sc= new Scanner(System.in);
  System.out.println("Enter the no");
   no= sc.nextInt();
  }
  void showTable()
  {
   for(int i=1;i<=10;i++)
    {
      table=i*no;
      System.out.println(no+" * "+i+"=="+table);
    }
  }
 
}
public class TableApp
{
 public static void main(String args[])
  {
   table t=new table();
   t.setVal();
   t.showTable();
  }
}