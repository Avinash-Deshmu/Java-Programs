
import java.sql.*;
public class DemoConnJDBC {
	public static void main(String args[])throws Exception
	{
		
		com.mysql.cj.jdbc.Driver d=new com.mysql.cj.jdbc.Driver();
		DriverManager.registerDriver(d);

        Connection cj=DriverManager.getConnection("jdbc:mysql://localhost:3306/april","root","root123");
        if(cj!=null)
        {
        	System.out.println("Database Connected Successfully");
        	
        	Statement smt=cj.createStatement();
        	int value=smt.executeUpdate("UPDATE Student set sname='Shital' where sid=102");
        	if(value>0)
        	{
        		System.out.println("Data inserted Successfull");
        	}
        	else
        	{
        		System.out.println("Something Went Wrong");
        	}
        	ResultSet rs=smt.executeQuery("Select * from Student");
        	System.out.println("ID\t Name\t Marks");
        	while(rs.next())
        	{
        		int id=rs.getInt(1);
        		String name=rs.getString(2);
        		int marks=rs.getInt(3);
        		System.out.println(id+"\t"+name+"\t"+marks);
        	}
        	
        }
        else {
        	System.out.println("Databse is Not Connected");
        }
		
		
	}

}
