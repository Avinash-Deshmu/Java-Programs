class mythread extends Thread
{
 public void run()
{
 System.out.println("This is Thread App");
}

}
public class ThreadApp
{
 public static void main(String args[])
 {
  mythread mt=new mythread();
  mt.start();
 }
}
