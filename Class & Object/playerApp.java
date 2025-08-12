import java.util.*;
class player
{
 private int id;
 private String name;
 private int run;
  
   public void setid(int id)
   {
    this.id=id;
    }
   public int getid()
   {
    return id;
    }
  public void setname(String name)
   {
    this.name=name;
    }
   public String getname()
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
class playerApp
{
 public static void main(String args[])
  {
   player p[]=new player[5];
Scanner sc  = new Scanner(System.in);
    for(int i=0;i<p.length;i++)
    {
        p[i]=new player();
        System.out.println("Enter the player id, name and run ");
        int id=sc.nextInt();
        String name=sc.nextLine();
        int run=sc.nextInt();
        p[i].setid(id);
        p[i].setname(name);
        p[i].setrun(run);
    }
     System.out.println("Display all player details");
    for(int i=0;i<p.length;i++)
     {
       System.out.println("id--"+p[i].getid()+"name--"+p[i].getname()+"run--"+p[i].getrun());
      }
  
   }
}