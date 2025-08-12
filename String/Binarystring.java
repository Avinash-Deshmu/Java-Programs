public class Binarystring
{
 public static void main(String args[]);
 {
  String s1="1001";
  String s2 = "11";
  int a=0,b=0,p=0;
  for(int i=s1.length();i>0;i--;p++)
  {
    if(s1.chatAt(i)=='1')
     {
      a=a+Math.pow(2,p);
     }
    System.out.println(a);
  }
 }
}