import java.util.*;
class interest
{
  int pamt, irate,dur;
  void setPrd(int pamt,int irate, int dur)
    {
     this.pamt = pamt;
     this.irate = irate;
     this.dur = dur;
    }

}
class Calculateinterest extends interest
{
  void calInterest()
   {
    int Interest= (pamt*irate*dur)/100;
    System.out.println("the total Interst is"+Interest);
    }
}
class InterestApp
{
 public static void main(String args[])
 {
  Scanner sc= new Scanner(System.in);
   System.out.println("Enter the amount of pamt,irate and duration");
   int pamt=sc.nextInt();
   int irate=sc.nextInt();
   int dur=sc.nextInt();
  
      
    Calculateinterest c=new Calculateinterest();
    c.setPrd(pamt,irate,dur);
    c.calInterest();
 }
}
