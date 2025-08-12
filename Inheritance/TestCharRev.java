class TestChar
{
 char c[];
   void setCharArray(char b[])
   {
    c=b;
   }
}
class ToUpperCase extends TestChar
{
   char[] convertToUpper()
    {
     for(int i=0;i<c.length;i++)
      {
        c[i]=(char)(c[i]-32);
      }
     return c;
    }
   void show()
    {
        for(int i=0;i<c.length;i++) 
         {
           System.out.printf("\t",c[i]);
         }
    }
}
class revWord extends TestChar
 {
    void revWord()
    {
     for(int i=c.length-1;i<c.length;i--)
      {
        System.out.print("\t"+c[i]);
      }
    }
 }
public class TestCharRev
{
   public static void main(String args[])
   {
    char c[]=new char[]{'a','v','i','n','a','s','h'};
    
     TestChar t=new TestChar();
     t.setCharArray(c);
 
    ToUpperCase tc=new ToUpperCase();
    tc.setCharArray(c);
    tc.convertToUpper();
    tc.show();

    revWord r=new revWord();
    r.setCharArray(c);
    r.revWord();

     
    
   }
}