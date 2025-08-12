import java.util.*;
class ArrayParent
{
  int a[];
  void setArray(int p[])
  {
    a=p;
   }
}
class ArrayC extends ArrayParent
{
  int b[]=new int[5];
  int S,end;
  void setindexes(int s,int End)
  {
   S=s;
   end=End;
  
  }
  int[] getsubarray()
  {
     for(int i=S-1;i<a.length;i++)
      {
       if(i<end)
         {
          b[i]=a[i];
         }
      }
    return b;
  }
   
}
class Arraysum extends ArrayParent
{
   int sum;
   void setValue(int v)
      {
       sum=v;
      }
   int[] findSubArrayWithSum()
     {
      int c[]=new int[a.length];
      int total=0;
      for(int i=0;i<a.length;i++)
        {
         if(total!=sum && total<sum)
           {
            total=total+a[i];
             c[i]=a[i];
           }System.out.println("\t");
         }
      return c;
     }  
}
public class Arraysub
{
  public static void main(String args[])
   {
    int a[]=new int[]{45,75,88,92,12};

   ArrayParent A1=new ArrayParent();
   A1.setArray(a);

    Scanner sc=new Scanner(System.in);
    System.out.println("enter the start index,and end index");
    int S=sc.nextInt();
    int end=sc.nextInt();
    
     ArrayC c1=new ArrayC();
     c1.setArray(a);
     c1.setindexes(S,end);
     c1.getsubarray();
 
    System.out.println("enter the value of sum");
    int sum=sc.nextInt();

    int result[]=c1.getsubarray();
   for(int i=0;i<result.length;i++)
   {
    System.out.print("\t"+result[i]);
   }
    Arraysum c2=new Arraysum();
    c2.setArray(a);
    c2.setValue(sum);
    c2.findSubArrayWithSum();
   }
}