import java.util.*;
public class firststring
{
  public static void main(String args[])
   {
     String s="   avinash";
     String s1=" deshmukh   ";
   
     String s2= s.concat(s1);
     System.out.println(s2);

      String s3=s2.toUpperCase();
     System.out.println(s3);
   
       String s4=s1.toLowerCase();
     System.out.println(s4);

     String s5=s3.trim();
      System.out.println(s5);



   /*  
     String name="sainath deshmuk";
     boolean b=name.endsWith("h");
     if(b)
       System.out.println("name ends with h");
     else
       System.out.println("name does not ends with h");
      */
  
    
   /*   
      String name="sainath deshmuk";
     boolean b=name.startsWith("a");
     if(b)
       System.out.println("name Starts with a");
     else
       System.out.println("name does not Starts with a");
    */

     /*  this is the split method

     String name="sainathdeshmukh@gmail.com";
     String words[]=name.split("@");
     System.out.println(words);
   */

    /*
     int result=s2.compareTo(s4);
     if(result==0)
       System.out.println("Strings are equal");
     else
       System.out.println("Strings are  Not equal");
     */


   }
}