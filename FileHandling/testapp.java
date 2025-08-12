class appA
{
    appA()
 {
  System.out.println("this  is class A");
 }
 
}

class appB extends appA
{
    appB()
 {

  System.out.println("this  is class B");
 }

}
public class testapp
{
 public static void main(String args[])
 {
  appB b= new appB();
  
  
 }
}