class Area
{
 Area(float redius)
  {
   System.out.println("area of circle is"+redius*redius*3.14f);  
 }
  Area(int length,int width)
  {
   System.out.println("area of rectangle is"+length*width);
   }
 }
 public class AreaApp
 {
  public static void main(String args[])
  {
   Area a1=new Area(10.10f);
   Area a2=new Area(5,6);
   }

 }
