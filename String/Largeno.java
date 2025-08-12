import java.lang.Long;
public class Largeno
{
 public static void main(String args[])
 {
  String str1 = "7777555511111111";
  String str2 =  "3332222221111";

   long l1=Long.parseLong(str1);
   long l2=Long.parseLong(str2);
   System.out.println(l1);
   System.out.println(l2);
   
   long l3=l1+l2;
   String str3=String.valueOf(l3);
   System.out.println(str3);
   

 }
}