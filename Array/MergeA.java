public class MergeA
{
 public static void main(String args[])
  {
   int a[]= new int[]{1,2,3,4,5};
   int b[]=new int[]{6,7,8,9,10};
   
    int result[]=getMergearr(a,b);
   for(int i=0;i<result.length;i++)
     {
       System.out.printf("%d\t",result[i]);

      }
    }
     public static  int [] getMergearr(int a[],int b[])
     {
      int c[]=new int[a.length+b.length];
      int k=0;
        for(int i=0;i<a.length;i++)
            {
             c[k]=a[i];
             k++;
             }
         for(int i=0;i<b.length;i++)
            {
             c[k]=b[i];
             k++;
             }
        return c;
       }
   }