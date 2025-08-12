import java.util.*;
class per
{
 int mark[];
 void setMarks(int[] marks)
  {
    mark=marks;
  }
}
class nine extends per
{
   int sum=0;
   void showNinePer()
    {
      
      for(int i=0;i<mark.length;i++)
     {
      sum=sum+mark[i];
     }
     
     int nineper=sum/6;
     System.out.println("the percentage of ten is"+nineper);
     }
}
class ten extends per
{
 int sum1=0,tenper;
 void showtenPer()
   {
    int min;
    int sum2=0;
    for(int i=0;i<mark.length;i++)
     {
      sum1=sum1+mark[i];
     }
     System.out.print(sum1);
     min=mark[0];
     for(int i=0;i<mark.length;i++)
      {
       if(min>mark[i])
        {
         min=mark[i];
        }
      }
      sum2=sum1-min;
     tenper=sum2/5;
     System.out.println("the percentage of ten is"+tenper);
   }
 }
class OPerApp
{
 public static void main(String args[])
 {
   int mark[]=new int[6];
   Scanner sc=new Scanner(System.in);
    System.out.println("Enter the marks of 6 subjects");
    for(int i=0;i<mark.length;i++)
     {
       mark[i]=sc.nextInt();
     }
   
    nine n=new nine();
    n.setMarks(mark);
    n.showNinePer();
   
    ten t=new ten();
    t.setMarks(mark);
    t.showtenPer();
    
  }
}