class Array
{
  int x[];
  int y[];
int z[];
 void setArray(int a[], int b[])
  {
   x=a;
   y=b;
    z=new int[a.length+b.length];
  
  }
 
  void performMerge()
  {
    int k=0;
    for(int i=0;i<x.length;i++)
      {
        z[k]=x[i];
        k++;
       }
      for(int i=0;i<y.length;i++)
       {
        z[k]=y[i];
        k++;
	}
    }
  
   int[] getmergeArray()
    {
      return z;
    }
}
public class MergeArray
{
  public static void main(String args[])
   {
      int a[]=new int[]{1,2,3,4,5};
      int b[]=new int[]{6,7,8,9,10};
    Array A=new Array();
    A.setArray(a,b);
    A.performMerge();
	c=A.getmergeArray();
 for(int i=0;i<c.length;i++)
{
System.out.print(c[i]);
 }   
    }
}
