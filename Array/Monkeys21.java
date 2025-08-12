import java.util.*;
public class Monkeys21
{
 public static void main(String args[])
  {
   
    Scanner sc= new Scanner(System.in);
    
   System.out.println("Enter the total no of Monkeys");
    int n= sc.nextInt();

    System.out.println("Enter the no.of eatable Bananas by single  monkey");
    int eb=sc.nextInt();

    System.out.println("Enter the no.of eatable Peanuts by single Momkey");
    int ep=sc.nextInt();
     
     System.out.println("Enter the no.of Bananas");
     int b=sc.nextInt();
     
     System.out.println("Enter the total no.of Peanuts");
     int p= sc.nextInt();
     
      int Bmonkeys=0;
      int Pmonkeys=0;
     if(n<=0 || eb<0 || ep<0 || b<0 || p<0 )
      {
       System.out.println("Invalid input");
       }
      else
        {
	  if(eb>0)
             Bmonkeys=b/eb;
	   if(ep>0)
              Pmonkeys=p/ep;
 
            int result=n-Bmonkeys-Pmonkeys;
            System.out.print(result+"Monkeys  are left on tree ");
	 }
    
   
   }
 }