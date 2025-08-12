class testarr
{
   int a[],b[];
   void acceptArray(int p[],int q[])
    {
     a=p;
     b=q;
    }
}
class Union
{
    void findUnionofArray()
      {
        
      }
}
class intersection
{
    void findIntersection()
     {
      
     }
}
class mergearray
{   
    void mergeArray()
     {
      int c[]=new int[a.length+b.length];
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
       for(int i=0;i<c.length;i++)
         {
          System.out.print(c[i]);
         }

     }
}
class TUIMArray
{
 public static void main(String args[])
  {
   int a[]=new int[]{10,20,30,40,50};
   int b[]=new int[]{15,25,35,45,55};
   
    mergearray m=new mergearray();
    m.acceptArray(a,b);
    m.mergeArray();
   }
}