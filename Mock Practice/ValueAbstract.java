abstract class Value
{
  int no1,no2;
 void setValue(int no1, int no2)
 {
  this.no1= no1;
  this.no2=no2;
 }
   abstract  int getResult();
   
}
class Power extends Value
{
  int getResult()
  {
   return (int)Math.pow(no1,no2);
  }
}
class SearchDigit extends Value
{
 
   int getResult()
   {
     
      int n1=no1;
      int n2= no2;
      int rem=0;
      Boolean flag=false;

     while(n1!=0)
      {
        rem=n1%10;
        n1=n1/10;
      
         if(n2==rem)
          {
           flag=true;
           break;
          }
          else
            flag=false;
       
       }
      if(flag)
        {
          return no2;
         }
       else
	{
         return -1;
	}
   }
  
}
public class ValueAbstract
{
 public static void main(String args[])
  {
     Power p= new Power();
     p.setValue(4,3);
     p.getResult();
     System.out.println(p.getResult());
   
      SearchDigit sd= new SearchDigit();
      sd.setValue(4252,5);
      sd.getResult();
      System.out.println(sd.getResult());
     
  }
}
