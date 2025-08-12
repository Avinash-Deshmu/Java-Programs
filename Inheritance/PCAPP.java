class P
{    static void show(){
     System.out.println("I am parent");
   }	   
}
class C extends P
{       static  void show()
	{   System.out.println("I am child method ");
	}
}
public class PCAPP
{      public static void main(String x[])
	{   P p1 = new C();
		p1.show();
            
	}
}
