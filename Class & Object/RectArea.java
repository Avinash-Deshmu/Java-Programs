import java.util.*;
class Area
{
 Scanner sc= new Scanner(System.in);
 int w,l;
 
 void setLW(int w,int l)
  {
    a=w;
    b=l;
   }
   void ShowArea()
    {
      System.out.printf("Area of rectacngel is%d\n",a*b);
     }
    
  }
public class RectArea
{
 public static void main(String args[])
 {
   Area a=new Area();
   a.setLW(10,5);
   a.ShowArea();
  }
}