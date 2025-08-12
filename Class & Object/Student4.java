import java.util.*;
class Std
{
 int a[];
 int sum=0,per;
 
   void setSMarks(int s[])
     {
      a=s;
     }
    void CalPer()
     {
       for(int i=0;i<a.length;i++)
         {
           sum=sum+a[i];
	   }
           per=(sum*100)/600;
      }
    void CheakGreade()
    {
     if(per>75 && per<=100)
      {
        System.out.println("Student In Distinction");
      }
     else if(per>60 && per<=75)
      {
        System.out.println("Student In First division");
       }

     else if(per>=50 && per<=60)
      {
        System.out.println("Student In Second division");
       }
     else if(per>40 && per<=50)
       {
        System.out.println("Student In third division");
       }
     else
       {
        System.out.println("Student is Fail");
       }

     }
}
public class Student4
{
 public static void main(String args[])
  {

  
   Scanner sc= new Scanner(System.in);
    int b[]= new int[6];
   System.out.println("Enter the array elements");
    for(int i=0;i<b.length;i++)
     {
      b[i]=sc.nextInt();
     }

    Std s= new Std();
    s.setSMarks(b);
    s.CalPer();
    s.CheakGreade();
  }
}

    