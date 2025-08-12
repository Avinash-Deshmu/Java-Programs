import java.util.*;
class perfect
{   int no,sum=0;
    void setValue()
    {
     Scanner sc=new Scanner(System.in);
     System.out.println("Enter the number");
     no=sc.nextInt();
    }
    void checkPerfect()
    {
       
        for(int i=1;i<no;i++)
        {
            if(no%i==0)
            {
               sum=sum+i; 
            }
        }
     if(sum==no)
        System.out.println(no+" Is Perfect Number");
      else
        System.out.println("Is not Perfect Number");

    }
}
public class CheakPerfect
{
    public static void main(String args[])
    {
        perfect p= new perfect();
        p.setValue();
        p.checkPerfect();
    }
}