import java.util.*;
class Employee
{
 private int id,sal;
 private String name;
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
 public void setSal(int sal)
 {
  this.sal=sal;
 }
 public int getSal()
 {
  return sal;
 }
}
public class EmpList
{
 public static void main(String args[])
 {
   List<Object> al=new ArrayList<>();
   Scanner sc= new Scanner(System.in);
   System.out.println("How many employee add");
   int no=sc.nextInt();
  
  Employee[] e=new Employee[no];
  for(int i=0;i<e.length;i++)
   { 
    System.out.println("Enter employee " +(i+1)+ " id,name sal");
    int id=sc.nextInt();
    sc.nextLine();
    String name=sc.nextLine();
    int sal=sc.nextInt();
     
    e[i]=new Employee();
    e[i].setId(id);
    e[i].setName(name);
    e[i].setSal(sal);

    al.add(e[i]);
   }
   
int i=1;
  for(Object a:al)
   {
   
    System.out.println("Emp  "+i+ " details");
   i++;
     Employee emp = (Employee) a;
    System.out.println("ID: " + emp.getId());
    System.out.println("Name: " + emp.getName());
    System.out.println("Salary: " + emp.getSal());
    System.out.println("");

   }
    System.out.println("Enter Your Choice");
    System.out.println("1.View all Employee Data");
    System.out.println("2.Search Employee by using its id");
    System.out.println("3.Delete Employee by using its id");
    System.out.println("4.Update Employee name by using its id");
    System.out.println("Find the same name employee");
    int choice=sc.nextInt();
    switch(choice)
    {
     case 1:
           for(Object a:al)
           {
             Employee em=(Employee) a;
             System.out.println("Id = "+em.getId());
             System.out.println("Name = " +em.getName());
	     System.out.println("salary = "+em.getSal());
	   }
          break;
     case 2:
            System.out.println("Enter the Id of Employee");
            int id=sc.nextInt();
           for(Object a: al)
              {
                  Employee em= (Employee) a;
                  if(em.getId()==id)
                  {
                  System.out.println("Id = "+em.getId());
                  System.out.println("Name = " +em.getName());
	          System.out.println("salary = "+em.getSal());
                  }
                 else
                  System.out.println("Employee Not Found");
                  break;
               }
          break;
    default:
       System.out.println("Wrong Choice");
       break;
     
     
     }
 }
}