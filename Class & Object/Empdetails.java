import java.util.*;
class emp
{
int id,bsal,p;
String name;
public void setPI(int empid  ,String empname ,int empsal)
 {
  id=empid;
  name=empname;
   bsal=empsal;
 }
 public void setProgress(int progress)
 {
    p=progress;
    if(p>60)
    {
     bsal=bsal+bsal*30/100;
    }
 }
 public void show()
  {
   System.out.println("Emp id= \t"+id);
   System.out.println(" Emp name= \t"+name);
   System.out.println("Emp sal= \t"+bsal);

  }
}
public class Empdetails3
{
 public static void main(String args[])
  {
    emp e=new emp();
    e.setPI(101,"avinsh",42000);
    e.setProgress(80);
    e.show();
   }
 }
