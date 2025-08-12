import java.util.*;
import java.util.Collection;
public class StudentHashMap
{
 public static void main(String args[])
 {
  LinkedHashMap<Integer,String > studmap=new LinkedHashMap<>();
       studmap.put(1,"avi");
       studmap.put(2,"vishal");
       studmap.put(3,"mudrul");
       for(Map.Entry<Integer, String > entry : studmap.entrySet())
               {
		System.out.println("ID :" + entry.getKey()  + ",Name : " + entry.getValue() );
               }

     Scanner sc= new Scanner(System.in);
     System.out.println("\n--- Student Map Menu ---");
            System.out.println("1. Add New Student");
            System.out.println("2. View All Students (Map.Entry)");
            System.out.println("3. Search Name using get() by ID");
            System.out.println("4. Search Name using containsKey()");
            System.out.println("5. Delete Student by ID");
            System.out.println("6. Update Student Name by ID");
            System.out.println("7. Show All Names (values())");
            System.out.println("8. Show All IDs (keySet())");
       
            System.out.print("Enter your choice ");
            int choice = sc.nextInt();
  
    switch(choice)
       {
	case 1:
             System.out.print("Enter Student id and name");
             int id=sc.nextInt();
             sc.nextLine();
             String name= sc.nextLine();
             studmap.put(id,name);
             break;

        case 2:
              for(Map.Entry<Integer, String > entry : studmap.entrySet())
               {
		System.out.println("ID :" + entry.getKey()  + ",Name : " + entry.getValue() );
               }
             break;

	case 3:
            System.out.println("enter the ID to search ");
           int std1=sc.nextInt();
            String b=studmap.get(std1);
             if(b!=null)
              {
                System.out.println("name is:"+b);
		}
             else
		{
                System.out.println("Student not present");
		}
             break;

	case 4:
             System.out.println("enter the ID to Check ");
             int sid=sc.nextInt();
             if(studmap.containsKey(sid))
              {
                System.out.println("name is:"+studmap.get(sid));
	      }
             else
	      {
                System.out.println("Student not present");
	      }
	    break;

	case 5:
             System.out.println("Enter Student id ");
             int studid=sc.nextInt();
             if(studmap.containsKey(studid))
              {
               studmap.remove(studid);
	       System.out.print("Data Removed Successfully");
               }
               else
                {
		System.out.println("Student not found");
                } 
             System.out.println("After removing data");
             for(Map.Entry<Integer,String> entry : studmap.entrySet())
              {
	       System.out.println("id :"+entry.getKey()+"\tName :"+entry.getValue());
              }
             break;

	case 6:
              System.out.println("Enter Student id ");
             int id1=sc.nextInt();
             if(studmap.containsKey(id1))
              {
               studmap.put(id1,"Baix");
	       System.out.print("Data Updated Successfully");
               }
               else
                {
		System.out.println("Student not found");
                }
               for(Map.Entry<Integer,String> entry:studmap.entrySet())
                {
		 System.out.println("id : "+entry.getKey()+"\tname : "+entry.getValue());
                }
             break;

	case 7:
              for(String sname: studmap.values())
                {
                 System.out.println(sname);
                }
             break;

        case 8:
              for(Integer studentID:studmap.keySet())
               {
		System.out.println(studentID);
		}
             break;

        default:
             System.out.println("Wrong choice");
            break;
	}
    }
}