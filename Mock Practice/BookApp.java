//Q7. WAP to create POJO class name as Book  with field id,name and price and author and input the book details and display it.
import java.util.*;
class Book
{
 private int id,price;
 private String name,author;

 public void setId(int id)
 {
   this.id= id;
 }
 public int getId()
  {
   return id;
  }
 public void setName(String name)
 {
  this.name= name;
 }
 public String getName()
 {
  return name;
 }
 public void setPrice(int price)
 {
   this.price= price;
 }
 public int getPrice()
  {
   return price;
  }
 public void setAuthor(String author)
 {
  this.author= author;
 }
 public String getAuthor()
 {
  return author;
 }
}
public class BookApp
{
 public static void main(String args[])
 {
  Scanner sc= new Scanner(System.in);
  System.out.println("How many books adds");
  int no= sc.nextInt();

  Book[] b=new Book[no];

  for(int i=0;i<no;i++)
  {
    System.out.println("Enter the Book Id, Book Name, Book Price,Author");
    int id=sc.nextInt();
    sc.nextLine();
    String name=sc.nextLine();
    int price=sc.nextInt();
    sc.nextLine();
    String author= sc.nextLine();

    b[i]= new Book();
    b[i].setId(id);
    b[i].setName(name);
    b[i].setPrice(price);
    b[i].setAuthor(author);
    System.out.println("");
  }
   System.out.println("Details of All Books");
   System.out.print(" Id \t ");
   System.out.print("Name \t \t");
   System.out.print("Price \t");
   System.out.print("Author \t");
System.out.println("");
  for(int i=0;i<no;i++)
  {
   System.out.println(b[i].getId()+"\t"+b[i].getName()+"\t"+b[i].getPrice()+"\t"+b[i].getAuthor());
    
  }
 }
}
