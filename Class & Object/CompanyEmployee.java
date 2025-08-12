import java.util.*;
public class CompanyEmployee
{
 public static void main(String args[])
  {
    int i;
   Employee e=new Employee();
   
    Scanner sc= new Scanner(System.in);
    int choice;
    while(true)
     {
      System.out.println("Enter your choice");
      System.out.println("1.Add Employee Details");
      System.out.println("2.Show Employee Details");
      System.out.println("3.Search Employee Using");
      System.out.println("4.Delete Employee Details");
      System.out.println("5.Update Employee Details");
      System.out.println("7.Sorting Employee ");
      System.out.println("8.Display the Employee details in heights salary");
      System.out.println("9.Display the Employee Details in (sal>10000 && sal<50000)");
      System.out.println("10.Exit");
      }
    choice=sc.nextInt();
     
    switch(choice)
    {
     case 1:
        for(i=0;i<=3;i++)
        {
        System.out.println("enter the employee id,name,address,salary,contact number,email");
        e[i].setid(sc.nextInt());
         sc.nextLine();
        e[i].setname(sc.nextLine());
        e[i].setaddress(sc.nextLine());
        e[i].setsal(sc.nextInt());
        sc.nextLine();
        e[i].setcontact(sc.nextLong());
        e[i].setemail(sc.nextLine());
       
        }
       break;
    
      case 2:
          c.setdeatails(e]);
         break;
       case 3:
          System.out.println("enter your choice for search");
          System.out.println("1.search using id");
	  System.out.println("1.search using name");
	  System.out.println("1.search using email");
	  System.out.println("1.search using sal");
	  System.out.println("1.search using address");
          int n=sc.nextInt();
         
   
    }

    
  }
}