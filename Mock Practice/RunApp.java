class myrunnable implements Runnable
{
 public void run()
  {
   System.out.println("This is Runnable Thread");
  }
}
public class RunApp
{
 public static void main(String args[])
 {
  Thread th= new Thread(new myrunnable());
   th.start();
  }

}