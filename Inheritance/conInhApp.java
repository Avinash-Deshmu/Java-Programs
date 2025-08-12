class a
{
  a(int x)
   {
    System.out.println("I am parent constructor "+x);
    }
}
class b extends a
{
  b()
   {
    super(100);
    System.out.println("I am child constructor ");
    
   }
}
public class conInhApp
{
 public static void main(String args[])
  {
   b B1=new b();
  }
}

