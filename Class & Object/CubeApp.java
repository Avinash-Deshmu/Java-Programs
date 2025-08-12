class cube
{
 cube(int x)
  {
   System.out.printf("cube of integer is%d\n",x*x*x);
  }
  cube(float x)
  {
   System.out.printf("cube of float is%f\n",x*x*x);
  }

 }
public class CubeApp
{
 public static void main(String args[])
 {
   cube c1=new cube(10);
   cube c2=new cube(10);
  }
}