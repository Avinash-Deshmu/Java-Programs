import java.util.*;
class vehical
{
  private String Vmodel;
   private int Rcno,speed,Fc,Fconsumption;
  protected  int FN,distance;
     vehical(String Vmodel,int Rcno, int speed,int Fc,int Fconsumption)
        {
          this.Vmodel=Vmodel;
          this.Rcno=Rcno;
          this.speed=speed;
          this.Fc=Fc;
          this.Fconsumption=Fconsumption;
        }
       String getVmodel()
       {
        return Vmodel;
       }
      int getRcno()
       {
        return Rcno;
       }
      int getspeed()
       {
        return speed;
       }
     int getFc()
       {
         return Fc;
	}
      int getFconsumption()
        {
          return Fconsumption;
        }


     
     public void fuelNeeded(int distance)
      {
       FN=(distance * getFconsumption()) / getFc();
      }
       int time;

      public void distanceCovered(int time)
       {
         distance=getspeed()*time;
       }
  
   public void display()
     {
      System.out.println("vehical model is--------->"+getVmodel());
      System.out.println("vehical Registration number is----->"+getRcno());
      System.out.println("vehical Speed is-------->"+getspeed()+"Km/h");
      System.out.println("vehical Fuel Capacity is------->"+getFc()+"Ltrs");
      System.out.println("vehical Fuel Consumption is----->"+getFconsumption()+"P/ltrs");
      System.out.println("vehical fule Needed for given distance is----->"+FN+"Ltrs");
      System.out.println("vehical distance covered in gevan time is----->"+distance+"Km");
     }
}
class  Truck extends vehical
{
  private int  CargoW;
  Truck(String Vmodel,int Rcno, int speed,int Fc,int Fconsumption,int CargoW)
    {
     super(Vmodel,Rcno,speed,Fc,Fconsumption); 
      this.CargoW=CargoW;
    }
   int getCargoW()
    {
     return CargoW;
    }
  public void display()
    {
	   super.display();
           System.out.println("vehical CargoWeight is----->"+getCargoW()+"kg");
    }
   

}
class Bus extends vehical
{
  private int passenger;
  Bus(String Vmodel,int Rcno, int speed,int Fc,int Fconsumption,int passenger)
    {
     super(Vmodel, Rcno,speed, Fc,Fconsumption);
     this.passenger=passenger;  
    }
   int getpassenger()
    {
     return passenger;
    }
   public void display()
    {
      super.display();
      System.out.println("No.of passengers in Bus is----->"+getpassenger());
    }

    
}
public class Transport
{
  public static void main(String args[])
   {
        String Vmodel;
        int Rcno,speed,Fc,Fconsumption,distance,time;

     Scanner sc=new Scanner(System.in);
      System.out.println("Enter the values of vmodel,registration no,speed,Fcapacity,fule cunsumption,distance,time");

        Vmodel=sc.nextLine();
        Rcno=sc.nextInt();
        speed=sc.nextInt();
        Fc=sc.nextInt();
        Fconsumption=sc.nextInt(); 
        distance=sc.nextInt();
        time=sc.nextInt();
     
      vehical v=new vehical(Vmodel,Rcno,speed, Fc ,Fconsumption);
      v.fuelNeeded(distance);
      v.distanceCovered(time);
      v.display();

     System.out.println("Enter the values of Cargo weight");
     int CargoW=sc.nextInt();
     Truck t=new Truck(Vmodel,Rcno,speed, Fc ,Fconsumption,CargoW);
     t.display();
 
    System.out.println("Enter the values no.of passenger ");
    int passenger=sc.nextInt();

    Bus b=new Bus(Vmodel,Rcno,speed, Fc ,Fconsumption,passenger);
    b.display();
     
   }
}
