import java.util.*;
class redius
{
 
private float redius;
private double pi=3.14;
public void setredius(float redius,double pi)
 {
  this.redius=redius;
  this.pi=pi;
 }
 public void Showarea()
 {
  System.out.println("the area of circle is"+redius*redius*pi);
 }
}
public class rediusApp1
{
 public static void main(String args[])
  {
    Scanner sc=new Scanner(System.in);
    redius R=new redius();
    R.setredius(4,3.14);
    R.Showarea();
   }
 }
