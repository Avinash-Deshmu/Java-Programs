public class Binaryaddapp
{
 public static void main(String args[])
 {
  String s1="1010";
  String s2 = "0111";
  double a=0,b=0;
  int p1=0,p2=0;
  for(int i=s1.length()-1;i>=0;i--)
  {
    if(s1.charAt(i)=='1')
     {
      a=a+(int)Math.pow(2,p1);
     }
    p1++;
  }
  System.out.println(a);

 for(int j=s2.length()-1;j>=0;j--)
   {
    if(s2.charAt(j)=='1')
     {
      b=b+Math.pow(2,p2);
     }
    p2++;
  }
  System.out.println(b);
 String s3="";
 int c=(int)a+(int)b;
 System.out.println(c);
  while(c!=0)
 {
  s3=s3+(c%2);
   c=c/2;
  }
 
 for(int i=s3.length()-1;i>=0;i--)
  {
   System.out.print(s3.charAt(i));
  }
 
 }
}