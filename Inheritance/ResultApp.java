import java.util.*;
class Per
{
    int s[],per;
    void calPer(int s[])
       {
          int sum=0,x=0,total;
          for(int i=0;i<s.length;i++)
            {
              sum=sum+s[i];
              x++;
            }
            total=x*100;
            per=(int)(sum/(float)total*100);
         System.out.println("percentage of std is--->"+per);
       } 
}
class CSE extends Per
{
  private String name, address, year;
  private int id ;
    CSE(String name ,int id, String address, String year )
     {
       this.name=name;
       this.id=id;
       this.address=address;
       this.year=year;
     }
    String getname()
      {
       return name;
      } 
     int getid()
     {
       return id;
      }
    String getaddress()
      {
       return address;
      } 
    String getyear()
      {
       return year;
      } 
 
    void showCsePer(int s[])
       {
         calPer(s);
       }
}
class ETC extends Per
{
  private String name, address, year;
  private int id ;
  ETC(String name ,int id, String address, String year)
    {
      this.name=name;
       this.id=id;
       this.address=address;
       this.year=year;
     }
    void showETCPer(int s[])
     {
       calPer(s);
     }
}
public class ResultApp
{
  public static void main(String args[])
   {
      int s[]=new int[5];
      Scanner sc=new Scanner(System.in);
      System.out.println("enter the marks ");
      for(int i=0;i<s.length;i++)
        {
          s[i]=sc.nextInt();
        }
    
      Per p=new Per();
       p.calPer(s);
       
       System.out.println("enter std details name,id,address,year");
       String name=sc.nextLine();
       int id=sc.nextInt();
       String address= sc.nextLine();
       String year=sc.nextLine();
    
      CSE c=new CSE(name ,id,address, year);
      c.showCsePer(s);
   
      ETC e=new ETC(name ,id,address, year);
      e.showETCPer(s);


    }
}

