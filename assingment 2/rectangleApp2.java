import java.util.*;
class rectangle
{
int len,wid;
public void setredius(int l,int w)
 {
  len=l;
  wid=w;
 }
 public void Showarea()
 {
  System.out.println("the area of rectange is"+len*wid);
 }
}
public class rectangleApp2
{
 public static void main(String args[])
  {
    rectangle R=new rectangle();
    R.setredius(4,6);
    R.Showarea();
   }
 }
