import java.sql.*;
import java.util.*;
public class BookApp {
	public static void main(String args[])throws Exception
   {
		Scanner sc= new Scanner(System.in);
		com.mysql.cj.jdbc.Driver d=new com.mysql.cj.jdbc.Driver();
		DriverManager.registerDriver(d);
		 Connection conn= DriverManager.getConnection("jdbc:mysql://localhost:3306/april","root","root123");
	do {
		 if(conn!=null)
		 {
			 System.out.println("");
			 //System.out.println("DataBase connected successfully");
			 Statement smt= conn.createStatement();
	
			 System.out.println("Enter your Choice");
			 System.out.println("1: Insert record in book table ");
			 System.out.println("2: delete book by using id and author name ");
			 System.out.println("3: update book price,name,pub using its id");
			 System.out.println("4: fetch all book details ");
			 System.out.println("5: fetch book by using its id ");
			 System.out.println("6: display book count author wise ");
			 System.out.println("7: display the book name by author wise");
			 System.out.println("8: Exit the Program");  
			 int choice=sc.nextInt();
			 
			 int value,bid,bprice;
			 String bname,author,publication;
			 ResultSet rs=null;
			 
			 switch(choice)
			 {
				 case 1:
					 System.out.println("Enter the Book id,name,price,Autorname,Publication");
					 bid=sc.nextInt();
					 sc.nextLine();
					 bname=sc.nextLine();
					 bprice=sc.nextInt();
					 sc.nextLine();
					 author= sc.nextLine();
					 publication= sc.nextLine();
				    value=smt.executeUpdate("insert into Book value("+bid+",'"+bname+"',"+bprice+",'"+author+"','"+publication+"')");
					 if(value>0)
					 {
						System.out.println("Data Added Sucessfully");
					 }
					 else {
						    System.out.println("Something went wrong"); 
					      }
					 
					  break;
				 case 2:
					     System.out.println("Enter id and name");
					     bid =sc.nextInt();
					     sc.nextLine();
					     bname =sc.nextLine();
					   value=smt.executeUpdate("delete from Book where id="+bid+" or name= '"+bname+"' ");
					   if(value>0)
					   {
						   System.out.println("Data Delelted Successfully");
					   }
					   else
						   System.out.println("Operation Unsuccessfull");
					   break;
				 case 3:
					 System.out.println("Enter new bookname,price,Publication"); 
					 bname=sc.nextLine();
					 bprice=sc.nextInt();
					 sc.nextLine();
					 publication= sc.nextLine();
					 System.out.println("Enter ther id where you update");
					 bid=sc.nextInt();
				     value=smt.executeUpdate("update Book set name='"+bname+"',price="+bprice+",publication='"+publication+"' where id="+bid+" ");
					 if(value>0)
					    System.out.println("Data Added Sucessfully");
					 else 
					     System.out.println("Something went wrong"); 
					 
					 break;
					 
				 case 4:
				     rs=smt.executeQuery("select *From Book");
				     System.out.println("ID\tName\tPrice\t Author\t Publication");
				     while(rs.next())
				     {
				    	 bid=rs.getInt(1);
				    	 bname=rs.getString(2);
				    	 bprice=rs.getInt(3);
				    	 author=rs.getString(4);
				    	 publication=rs.getString(5);
				    	 System.out.println(bid+"\t"+bname+"\t"+bprice+"\t  "+author+"\t  "+publication);
				     }
				   
				   break;
				   
				 case 5:
					
					 System.out.println("Enter ther id ");
					 bid=sc.nextInt();
					 rs=smt.executeQuery("Select *from Book where id="+bid+" ");
					 if(rs.next())
					 {
					   System.out.println("ID\tName\tPrice\t Author\t Publication");
					   System.out.println(rs.getInt(1)+"\t"+rs.getString(2)+"\t"+rs.getInt(3)+"\t  "+rs.getString(4)+"\t  "+rs.getString(5));
					 }
					 else
					 {
						 System.out.println("Record not found");
					 }
					 rs.close();
					 break;
					 
				 case 6:
				   rs=smt.executeQuery("select count(author) from Book");
				   if(rs.next())
				   {
					 int count=rs.getInt(1);
					 System.out.println("Books count=="+count);
				   }
				   rs.close();
				   break;
				  
				 case 7:
					   rs=smt.executeQuery("select author,name from Book order by author, name");
					   System.out.println("author \t bname");
					   while(rs.next())
					   {
						   author=rs.getString(1);
						   bname=rs.getString(2);
						   System.out.println(author+" \t "+bname);
					   }
					   rs.close();
					   break;
				
				 case 8:
					    System.out.println("Exiting the Program. Thank you!");
					    smt.close();
					    conn.close();
					    System.exit(0);
					    break;
				 
			   }
				
		   }
		 
		   else {
			     System.out.println("Faild to connect DataBase");
		        }		 
		 }
	while(true);
			
		
	}
}
