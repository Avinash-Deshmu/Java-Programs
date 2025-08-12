import java.util.*;
abstract class Bank
{
  double amount;
   double balance=0;
 abstract double deposite(double amount);
 abstract double withdraw(double amount);
  void  setBalance(double balance)
  {
    this.balance= balance;   
  } 
  abstract double getBalance();
}
class SavingBank extends Bank
{
   double cb;
   void setBalance(double balance)
   {
   this.balance= balance;
   this.cb=balance;
   } 
   
  double deposite(double amount)
  {
   cb= cb+amount-2;
   return cb;
  }
  double withdraw(double amount)
  {
   cb=cb-amount-2;
   return cb;
  }
  double getBalance()
  {
   return cb;
  }
 
}
class CurrentBank extends Bank
{
   double cb;
   void setBalance(double balance)
   {
   this.balance= balance;
   this.cb=balance;
   }
   
  double deposite(double amount)
  {
   cb= balance+amount-4;
   return cb;
  }
  double withdraw(double amount)
  {
   cb=balance-amount-4;
   return cb;
  }
  double getBalance()
  {
   return cb;
  }
 
}

public class BankApp
{
 public static void main(String args[])
 {
   Scanner sc= new Scanner(System.in);

    System.out.println("Select  your Account"); 
     System.out.println("1.Saving Account");
     System.out.println("2.Current Account");
     int choice=sc.nextInt();
     switch(choice)
      {
        case 1:
    		SavingBank sb= new SavingBank();
          
          	System.out.println("enter the balance");
	        int balance= sc.nextInt();
  	  	sb.setBalance(balance);
                System.out.println("Current Balance: " + sb.getBalance());
            
               System.out.println("Select your transection\n 1.Deposite Amount\n 2.Widraw Amount");
               int transection1= sc.nextInt();
               switch(transection1)
               {
                case 1:
              		System.out.println("enter the deposit amount ");
   	 		double Damt= sc.nextInt();
   	 		sb.deposite(Damt);
   	 		System.out.println("Balance after the Deposit");
   	 		System.out.println("Current Balance=="+sb.getBalance());
			break;

               case 2:
   	 		System.out.println("enter the Widraw amount ");
   	 		double Wamt= sc.nextDouble();
   	 		sb.withdraw(Wamt);
   	 		System.out.println("Balance after the Withdraw");
   	 		System.out.println(sb.getBalance());
			break;
              default:
                      System.out.println("Wrong Choice");
                      break;
              }
       
         break;
   
      case 2:
          CurrentBank cb= new CurrentBank();

 	  System.out.println("enter the balance");
	  int balance1= sc.nextInt();
  	  cb.setBalance(balance1);
        
         System.out.println("Select your transection\n 1.Deposite Amount\n 2.Widraw Amount");
         int transection= sc.nextInt();
               switch(transection)
               {
                case 1:
  	 		System.out.println("enter the deposit amount ");
   	 		double Damt1= sc.nextInt();
   	 		cb.deposite(Damt1);
   	 		System.out.println("Balance after the Deposit");
   	 		System.out.println("Current Balance=="+cb.getBalance());
			break;
 			
                 case 2:
   	 		System.out.println("enter the Widraw amount ");
   	 		double Wamt1= sc.nextDouble();
   	 		cb.withdraw(Wamt1);
   	 		System.out.println("Balance after the Withdraw");
   	 		System.out.println(cb.getBalance());
			break;

	       default:
            		System.out.println("Wrong Choice");
           		 break;
             }
         break;
      default:
             System.out.println("Wrong Choice");
            break;

      }
 }
}