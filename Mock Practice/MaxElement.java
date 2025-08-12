public class MaxElement
{
 public static  void main(String args[])
{
 int a[]=new int[]{1,4,3,2,5,2,4,7};
  int max=0,min=a[0];
   for(int i=0;i<a.length;i++)
    {
       if(a[i]>max)
        max=a[i];
    }
   System.out.println("Maximum Element is"+max);
   int smax=0;
  for(int i=0;i<a.length;i++)
   {
    if(a[i]>smax && a[i]<max)
     smax=a[i];
   }
   System.out.println("Second Max Element is "+smax);
}
}