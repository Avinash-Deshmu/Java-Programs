import java.util.HashMap;
import java.util.Map;
public class PrecedanceWord
{
	public static void main(String[] args) {
	  
	     
	  
		Map <Character,Character> hm=new HashMap<>();
		hm.put('O','T');
		hm.put('K','O');
		hm.put('L','I');
		hm.put('I','N');
		hm.put('T','L');
		
		String s="OTKLIN";
		String s1="";
		for(int i=0;i<s.length();i++)
		{ 
		    if(hm.containsValue(s.charAt(i)))
		    {
		       continue;
		    }
		    else
		    {
		        System.out.println();
		       s1=s1+s.charAt(i);
		    }
		}
   	    System.out.println(s1);
		for(Map.Entry<Character,Character> entry:hm.entrySet())
		{
		   	char c=s1.charAt(s1.length()-1);
		    System.out.println("\n the last Character of String== "+c);
		    s1=s1+hm.get(c);
		    System.out.println("this is Current string is---->"+s1);
		}
		 System.out.println("The fial String is--->"+s1);
	}
}