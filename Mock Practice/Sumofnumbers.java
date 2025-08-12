import java.util.*;
public class Sumofnumbers
{
public static void main(String args[])
{
   Scanner sc= new Scanner(System.in);
   System.out.println("Enter the number");
   int no=sc.nextInt();
   int i=1,sum=0;
    while(i<=no)
    {
      sum+=i;
      i++;
    }
   System.out.println("Sum of all Numbers is"+sum);
}
}