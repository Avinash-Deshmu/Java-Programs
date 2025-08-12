import java.util.*;
class ConvertU
{  
  char c[]; 
  void setCharArray(char ch[]) 
  { 
   c=ch; 
  } 
   void convertToUpperCase() 
   {
    for(int i=0;i<c.length;i++)
     {
      c[i]=(char)(c[i]-32);
      System.out.printf("%c\t",c[i]);
     }
   } 
} 
public class ConvertToUpperApp6
{
public static void main(String argsS[]) 
{  
 Scanner sc=new Scanner(System.in); 
 char ch[] =new char[7];
 System.out.print("Enter the array elements");
 for(int i=0;i<ch.length;i++)
  {
   ch[i]=sc.next().charAt(0);
   }
 ConvertU C=new ConvertU();
 C.setCharArray(ch);  
 C.convertToUpperCase(); 
} 
} 