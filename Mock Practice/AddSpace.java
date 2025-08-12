public class AddSpace
{
 public static void main(String args[])
 {
  String s="LeetCodeHelpsMeLearn";
  int space[]=new int[]{8,13,15};

    int spaceindex=0;
   StringBuilder sb=new StringBuilder();
      for(int i=0;i<s.length();i++)
   	{
         if(spaceindex<space.length && i==space[spaceindex])
           {
             sb.append(" ");
             spaceindex++;
           }
         sb.append(s.charAt(i));
        }
   
  System.out.println(sb.toString());
 }
} 