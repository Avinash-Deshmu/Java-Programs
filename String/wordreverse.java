public class wordreverse
{
 public static void  main(String args[])
 {
   String s="java is fun";
   String a[]=s.split(" ");
   
   for(int i=0;i<a.length;i++)
   {
    for(int j=0;j<a[i].length();j++)
    {
     System.out.print(a[i].charAt(a[i].length()-1-j));
    }
   System.out.print(" ");

   }
 }

}