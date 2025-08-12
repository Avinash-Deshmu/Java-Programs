import java.util.*;
public class evenlength
{
  public static void main(String args[])
   {
     Scanner sc= new Scanner(System.in);
     System.out.println("Enter the string ");
     String s= sc.nextLine();
    

      String words[]=s.split(" ");
      for(int i=0;i<words.length;i++)
       {
         if(words[i].length()%2==0)
           {
            System.out.printf("\t"+words[i]);
           }
       }
      
   }
}