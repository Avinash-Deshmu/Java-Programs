import java.util.*;
public class leadingzero
{
 public static void main(String args[])
 {
   Scanner sc=new Scanner(System.in);
   System.out.println("enter the String");
  String s=sc.nextLine();
  
   /* a[]=new int[s.length()];
   for(int i=0;i<s.length();i++)
    {
     char ch=s.charAt(i);
     a[i]=Character.getNumericValue(ch);
    }
  */
   String a[]=new String[s.length()];
   {
    for(int i=0;i<a.length;i++)
    {
      a[i]=s[i];
    }
   }
   int count=1;
   System.out.println("Before Delelting ");
    for(int i=0;i<a.length;i++)
    {
     System.out.print(a[i]);
    }

   for(int i=0;i<a.length;i++)
   {
    if(a[i]==0 && a[i+1]==0)
      {
       count++;
      }
     else{
          break;
         }
   }
     System.out.println("");
    System.out.println("After deleting leading zero");
   for(int i=count;i<a.length;i++)
    {
     System.out.print(a[i]);
    }
 }
}