import java.util.*;
class Player
{
 private int id;
 private String name;
private int run;
 public void setId(int id)
 {
   this.id=id;
 }
 public int getId()
  {
  return id;
  }
 public void setName(String name)
 {
   this.name=name;
 }
 public String getName()
  {
  return name;
  }
 public void setrun(int run)
 {
   this.run=run;
 }
 public int getrun()
  {
  return run;
  }
}
public class PlayerApp
{
 public static void main(String args[])
 {
   Scanner sc= new Scanner(System.in);
   System.out.println("Enter how many player you add");
   int no=sc.nextInt();

    Player[] p=new Player[no];

   for(int i=0;i<no;i++)
   {
     System.out.println("Enter the id , name and run");
      int id=sc.nextInt();
      sc.nextLine();
      String name=sc.nextLine();
      int run=sc.nextInt();
 
    
     p[i]=new Player();
    p[i].setId(id);
    p[i].setName(name);
    p[i].setrun(run);
    
   System.out.println("");
 }
     System.out.println("Details of all Players");
      System.out.print(" Id \t");
     System.out.print("name \t");
     System.out.print("Run");
     System.out.println("");
for(int i=0;i<no;i++)
{

    System.out.print(p[i].getId());
    System.out.print("\t"+p[i].getName());
    System.out.print("\t"+p[i].getrun());
  System.out.println("");

}
 
   
 }
}