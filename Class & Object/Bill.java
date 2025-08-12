public class Bill
{
int sum=0;
int total;
  void setCD(Customer ...c)
  {
    for(int i=0;i<c.length;i++)
     {
       System.out.print("cust id"+c[i].getid()+"\t");
       System.out.print("cust name"+c[i].getname()+"\t");
       System.out.print("cust address"+c[i].getaddress()+"\t");
       System.out.println("\n");
      }
  }
 void caldisplaybill(Product ...p)
   {
    System.out.print("prod Id \t"+"prod name \t"+"prod qty \t"+"prod rate \t"+"prod total");  
    System.out.println();
   
    for(int i=0;i<p.length;i++)
    {
     System.out.print(p[i].getid()+"\t\t");
     System.out.print(p[i].getname()+"\t\t");
     System.out.print(p[i].getqty()+"\t\t");
     System.out.print(p[i].getrate()+"\t\t");
      total=p[i].getqty()*p[i].getrate();
     System.out.print(total+"\t\t");
        sum=sum+total;
      System.out.println("");
    }
    System.out.println("-----------------------------------------------------------------");
    System.out.println("\t\t\t\t"+"grand total is ="+sum);
   }
}