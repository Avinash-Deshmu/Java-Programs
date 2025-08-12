import java.util.*;
class duck
{
 Scanner sc= new Scanner(System.in);
  int i,no,rev,rem,temp;
  Boolean flag=false;
   
   void Acceptno()
    {
     System.out.println("enter the number");
      no= sc.nextInt();
   
     }
     boolean isDuck()
      {
        
        while(no!=0)
          {
            rem=no%10;
            no=no/10;
            if(rem==0)
              {
                flag=true;
                break;
		}
            }
        return flag;
       
	}	
}
public class DuckApp
 {
  public static void main(String args[])
  {
    
   duck d= new duck();
   d.Acceptno();
   d.isDuck();
     if(d.isDuck())
           {
            System.out.println("It is duck number");
	    } 
          else
            System.out.println("not a dcuck number");
                   
   }
 }
