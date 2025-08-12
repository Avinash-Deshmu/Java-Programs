class binarystring
{
  int decimal1;
  binarystring(String str1)
  {
   decimal1=Integer.parseInt(str1,2); // Convert binary to decimal
  }
}
class binaryadd extends binarystring
{
 String str3;
 int decimal2,decSum;
  
 binaryadd(String str1,String str2)
 {
   super(str1); // Calls parent class constructor
   decimal2=Integer.parseInt(str2,2);  // Convert second binary to decimal
   decSum=decimal1+decimal2;
  
   str3=Integer.toBinaryString(decSum); // Convert sum back to binary
  }
 public String getBinary()
 {
  return str3;
 } 
}
public class AdditionApp
{
 public static void main(String args[])
 {
  binaryadd b=new binaryadd("1001","11");
   String s=b.getBinary();
   System.out.println(s);
 }
}