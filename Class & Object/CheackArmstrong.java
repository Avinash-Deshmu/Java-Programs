import java.util.*;
class Armstrong
{
 Scanner sc= new Scanner(System.in);
 boolean flag=false;
 int no,rem,count=0,temp,sum=0;
  
  void setValue(int n)
  {
   no=n;
   } 
  
  boolean isArmstrong()
  {
    temp=no;
    int x=no;
    while(no!=0)
     {
       rem=no%10;
       no=no/10;
       count++;
      }
      
     no=temp;
     while(no!=0)
       {
            rem=no%10;
            int result=1;
            for(int i=0;i<count;i++)
              {
               result=result*rem;
	      }
            sum=sum+result;
            no=no/10;
        }
        if(sum==x)
         {
          flag=true;
          } 
      return flag;
          
     }
   }
public class CheackArmstrong
{
 public static void main(String args[])
  {
    Armstrong a=new Armstrong();
    a.setValue(123);
    a.isArmstrong();
    if(a.isArmstrong())
      {
        System.out.println("this is Armstrong Number");
      }
      else
        {
          System.out.println("this is Not  Armstrong Number");
	}
    }
}