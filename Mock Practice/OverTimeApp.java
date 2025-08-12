import java.util.*;
class Employee
{
 int id,TWHrs,salary,overtimehrs;
 String name;
 Employee(int id, String name, int TWHrs )
  {
   this.id=id;
   this.name=name;
   this.TWHrs=TWHrs;
   this.overtimehrs=0;
   this.salary=0;
  }
  public void Show()
  {
    System.out.println("id="+id+"\tname="+name+"\tTotalWorkinghHrs="+TWHrs+"\t OverTimeHrs="+overtimehrs+"\t OverTimeSalary="+salary);
  }
}

public class OverTimeApp
{
 
  public static void setEmployee(Employee[] em)
  {
    Scanner sc= new Scanner(System.in);
	for(int i=0;i<em.length;i++)
   	   {
 	   System.out.println("Enter the Employee Details id, Name,TotalWorkinghHrs");
	   int id=sc.nextInt();
 	   sc.nextLine();
	   String name=sc.nextLine();
  	   int TWHrs= sc.nextInt();

   	 em[i]= new Employee(id,name,TWHrs);
     	 }
  } 

 public static void calOverTime(Employee[] em)
  {
    for(int i=0;i<em.length;i++)
    {
     if(em[i].TWHrs>40)
      {
       em[i].overtimehrs=em[i].TWHrs-40;
       em[i].salary=em[i].overtimehrs*50;
      }
    } 
  }
 public static void main(String args[])
 {
   Employee[] e= new Employee[2];
   
    setEmployee(e);
    calOverTime(e);
   for(int i=0;i<e.length;i++)
   {
    e[i].Show();
  }
   
 }
}