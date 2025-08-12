class Company
{
 Employee employee;
  
 public void setdeatails(Employee ...e)
  {
    for(int i=0;i<e.length;i++)
    {
     System.out.print("id="+e[i].getid());
     System.out.print("name="+e[i].getname());
     System.out.print("address="+e[i].getaddress());
      System.out.print("salary="+e[i].getsal());
     System.out.print("Number="+e[i].getcontact());
     System.out.print("Email id="+e[i].getemail());
     System.out.println();

    }
  } 
}