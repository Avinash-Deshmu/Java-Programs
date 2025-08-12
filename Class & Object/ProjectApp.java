class project
{
 private int id,price;
 private String name;
 public void setid(int id)
 {
  this.id=id;
 }
 public int getid()
 {
  return id;
 }
public void setname(String name)
 {
  this.name=name;
 }
 public String getname()
 {
  return name;
 }
public void setprice(int price)
 {
  this.price=price;
 }
 public int getprice()
 {
  return price;
 }
}
public class ProjectApp
{
 public static void main(String args[])
 {
  project p= new project();
  p.setid(101);
  p.setname("avinash");
  p.setprice(1000);
  System.out.println("id is"+p.getid());
  System.out.println("name is"+p.getname());
  System.out.println("price is"+p.getprice());
}
}