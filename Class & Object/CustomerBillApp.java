public class CustomerBillApp
{
 public static void main(String args[])
 {
  Bill b=new Bill();

 Customer c=new Customer();
   c.setid(1);
   c.setname("ABC");
   c.setaddress("Warje");

   b.setCD(c);
  Product p1= new Product();
   p1.setid(1);
   p1.setname("A");
   p1.setqty(10);
   p1.setrate(10);

Product p2= new Product();
   p2.setid(2);
   p2.setname("B");
   p2.setqty(10);
   p2.setrate(100);

 Product p3= new Product(); 
   p3.setid(3);
   p3.setname("C");
   p3.setqty(20);
   p3.setrate(50);
   
  
   
    
    b.caldisplaybill(p1,p2,p3);
   
    }
}
   
    
   