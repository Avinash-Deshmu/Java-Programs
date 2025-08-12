import java.util.*;
class StringData
{
 String str;
 StringData(String data)
 {
  this.str=data;
  System.out.println(str); 
 }
 int getLength()
 {
  int no=0;
  for(int i=0;i<str.length();i++)
     {
	no++;
     }
  return no ;
 }
 StringBuffer getConcat()
 {
  StringBuffer sb= new StringBuffer();
  
   for(int i=0;i<str.length();i++)
      {
        char ch=str.charAt(i);
	if(Character.isLowerCase(ch))
         {
           sb.append(Character.toUpperCase(ch));
         }
        else
         {
          sb.append(ch);
         }
      }
    return sb;

 }
 StringBuffer gerRev()
  {
    StringBuffer sb= new StringBuffer();
      
     for(int i=0;i<str.length();i++)
        {
         sb.append(str.charAt((str.length()-1)-i));
         
        }
    return sb;

  }

 
  
}
public class StringOpApp
{ 
 public static void main(String x[])
 {
    Scanner sc= new Scanner(System.in);
    System.out.println("Enter the String");
    String str= sc.nextLine();

     StringData sd= new StringData(str);
    
     
    System.out.println("Enter your Choice");
    System.out.println("1.Calculate length of String");
    System.out.println("2.convert lower case to upper case");
    System.out.println("3.Reverse the String");
    int choice= sc.nextInt();
    switch(choice)
     {
      case 1:  
               System.out.println(sd.getLength());
               break;
      case 2:
                System.out.println(sd.getConcat());
                break;
      case 3:
 		System.out.println(sd.gerRev());
          	break;
      default:
              System.out.println("Wrong Choice");
              break;

     }
 }
}
