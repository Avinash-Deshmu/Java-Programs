class student
{
 int a[]=new int[]{50,80,90,80,95};
  int per,sum=0;
 public void setmarks(int m[])
 {
  a=m;
  }
  public void calculateper()
  {
   for(int i=0;i<a.length;i++)
    {
     sum=sum+a[i];
    }
    System.out.println("sum of all subjects is"+sum);
   per=(int)((sum/500.0)*100);
   System.out.println("aggregate of student is"+per);
  }
  public void checkGrades()
  {
   if(per>75 &&per<=100)
     {
      System.out.println("Student in distinction");
     }
    else if(per>60 &&per<=75)
     {
      System.out.println("Student in first division");
     }
    else if(per>=50 &&per<=60)
     {
      System.out.println("Student in Second division");
     }
    else if(per>40 &&per<=50)
     {
      System.out.println("Student in third division");
     }
    else
     {
      System.out.println("Student is failed");
     }
  }
}
public class Studentapp4
{
  public static void main(String args[])
  {
   int a[]=new int[]{50,80,90,80,95};
   student s=new student();
   s.setmarks(a);
   s.calculateper();
   s.checkGrades();
  }
}