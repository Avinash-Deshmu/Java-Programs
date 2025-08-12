class Book
{
 private int id;
 private String name;
 private String author;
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
 public void setauthor(String author)
 {
  this.author=author;
 }
 public String getauthor()
  {
   return author;
  }
}
class library
{
 private Book b1;
 void setbook(Book b1)
 {
   this.b1=b1;
 }
void showBook()
{
 System.out.println(b1.getid()+"\t"+b1.getname()+"\t"+b1.getauthor());
}

}
public class LibApp
{
public static void main(String args[])
{
 Book b= new Book();
 library r=new library();
 b.setid(1);
 b.setname("let us");
 b.setauthor("yashwant kanetkar");

r.setbook(b);
r.showBook();
}
}