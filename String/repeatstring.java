public class repeatstring
{
 public static void main(String args[])
 {
  String s="hello is hello  hello hello and hello is my  name";
  String a[]=s.split(" ");
  
   int count,result;

   for(int i=0;i<a.length;i++)
     { 
       count=1;
      for(int j=i+1;j<a.length;j++)
       {
      /*
        result=a[i].compareTo(a[j]);
        if(result==0)
          {
           count++;
          }
       */
       if(a[i].equals(a[j]))
        {
         count++;
        }
       }
     if(count>1)
          {
            System.out.println(a[i]+"\t count"+count);
          }
      }
  
 }
}