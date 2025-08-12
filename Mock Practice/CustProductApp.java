import java.util.*;
class Customer
{
 private int id;
 private String name,number;
 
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
 public void setNumber(String number)
 {
  this.number=number;
 }
 public String getNumber()
 {
  return number;
 }
}


class Product   
{
   private int pid,qty,rate;
   private String pname;
   
   public void setPid(int pid)
  {
   this.pid=pid;
  }
  public int getPid()
  {
    return pid;
  }
public void setPname(String pname)
 {
  this.pname=pname;
 }
 public String getPname()
 {
  return pname;
 }
 public void setQty(int qty)
  {
   this.qty=qty;
  }
  public int getQty()
  {
    return qty;
  }
 public void setRate(int rate)
  {
   this.rate=rate;
  }
  public int getRate()
  {
    return rate;
  }
}
class Bill
{
   int Total=0;
   int GrandTotal=0;
  void calBill(Customer c,Product ...p)
  {
    System.out.println("*------------Customer Details-----------*");
    System.out.println("Customer Name : "+c.getName()+"\n Mobile : "+c.getNumber());
    System.out.println("*------------Product Details-----------*");
    System.out.println("id\t"+"name\t"+"qty\t"+"Rate\t"+"Total");
     
    for(int i=0;i<p.length;i++)
    {
      Total=p[i].getQty()*p[i].getRate();
      System.out.println(p[i].getPid()+"\t"+p[i].getPname()+"\t"+p[i].getQty()+"\t"+p[i].getRate()+"\t"+Total);
      GrandTotal=GrandTotal+Total;
    }
   System.out.println("--------------------------------------");
   System.out.println("           Grand Total : "+GrandTotal);  
  }
  
}
public class CustProductApp
{
 public static void main(String args[])
 {
   Scanner sc= new Scanner(System.in);
   System.out.println("Enter Customer id,name,number");
   int id=sc.nextInt();
   sc.nextLine();
   String name=sc.nextLine();
   String number=sc.nextLine();
   
   Customer c=new Customer();
   c.setId(id);
   c.setName(name);
   c.setNumber(number);
 
   System.out.println("Enter the Number of Products");
   int no=sc.nextInt();
    
   Product[] p=new Product[no];
       for(int i=0;i<no;i++)
        {
   	  System.out.println("Enter Pid,Pname,qty & rate");
     	  int pid=sc.nextInt();
          sc.nextLine();
     	  String pname=sc.nextLine();
      	  int qty=sc.nextInt();
      	  int rate=sc.nextInt();

      	 p[i]=new Product();

      	 p[i].setPid(pid);
      	 p[i].setPname(pname);
      	 p[i].setQty(qty);
         p[i].setRate(rate); 
        }

  Bill b= new Bill();
  b.calBill(c,p);
 }
}