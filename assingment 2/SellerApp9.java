import java.util.*;
class Seller
{
 int sp,cp;
 void AcceptSCprice(int Sprice,int Cprice)
 {
  sp=Sprice;
  cp=Cprice;
 }
 void showProfitLoss()
  {
   int result=sp-cp;
   if(sp>=cp)
     {
      System.out.println("the total profit is =\t"+result);
     }
   else if(sp<=cp)
    {
     System.out.println("the total Loss is=\t"+result);
    }

  }
}
public class SellerApp9
{
  public static void main(String args[])
  { 
   Scanner sc=new Scanner(System.in);
    System.out.println("Enter the Cost price");
    int cp=sc.nextInt();
    System.out.println("Enter the Selling price");
    int sp=sc.nextInt();
   Seller S=new Seller();
   S.AcceptSCprice(sp,cp);
   S.showProfitLoss();

   
  }
}
