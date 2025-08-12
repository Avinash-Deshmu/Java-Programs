class Convert
{
  char c[];
  void setCharArray(char ch[])
  {
    c=ch;
   }
  void converToUpper()
   {
    for(int i=0;i<c.length;i++)
     {
      if(c[i]>=97 &&c[i]<=122)
       {
        c[i]=(char)(c[i]-32);
        System.out.printf("%c\t",c[i]);
       }
     }
   } 
}
public class ConverUpperCase6
{
  public static void main(String args[])
   {
    char c[]=new char[]{'a','v','i','n','a','s','h'};
    Convert c1=new Convert();
    c1.setCharArray(c);
    c1.converToUpper();
    
   }
}