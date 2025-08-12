class emp
{
 String name;
 int id,bsal,isal;
    void setPI(String na,int id1,int sal)
    {
     name=na;
     id=id1;
     bsal=sal;
     isal=sal; 
    }
    void setProgress(int progress)
    {
        if(progress>60)
          {
           isal=bsal+bsal*30/100;
           
	   }
           else
            System.out.println("No Increment");
          
       }
    void Show()
     {
      System.out.println("employee name = "+name);
      System.out.println(" emp id = "+id);
      System.out.println("emp basic sal = "+bsal);
      System.out.println("incremental salary = "+isal);

      }
    
}
public class Employee3
{
 public static void main(String args[])
  {
    emp e=new emp();
    e.setPI("avinash", 101, 15000);
    e.setProgress(55);
    e.Show();
   }
}