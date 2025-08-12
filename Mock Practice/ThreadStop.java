import java.lang.*;
class abc extends Thread
{
 public void run()
  {
     try
      {
       for(int i=0;i<4;i++)
           {
		
                if(i==1)
                    {
                      stop();
                    }
                System.out.println("This is" +i+ " of abc  ");
                sleep(5000);
           }
      }
    catch(Exception ex)
      {
        System.out.println("Error is "+ex);
     }
  }
}
class xyz extends Thread
{
  public void run()
  {
     try
      {
       for(int i=0;i<3;i++)
         {
          System.out.println("This is" +i+ " of xyz  ");
           sleep(5000);
         }
      }
    catch(Exception ex)
      {
        System.out.println("Error is "+ex);
     }
  }
}
public class ThreadStop
{
 public static void main(String args[])
 {
    abc a=new abc();
    a.start();
    
    xyz x=new xyz();
    x.start();
 }
}