import java.util.HashMap;
public class MainHash
{
	public static void main(String[] args) {
	    
	    int arr[]={10,20,10,30,40,20,10,50};
	    HashMap<Integer,Integer> hm=new HashMap<>();
	    
	    for(int num: arr)
	    {
	        if(hm.containsKey(num))
	        {
	            hm.put(num, hm.get(num)+1);
	        }
	        else
	        {
	            hm.put(num,1);
	        }
	    }
	    
	    	System.out.println("Occurence of numbers");
	    for(int key : hm.keySet())
	    {
	        		System.out.println("Element "+ key +" occures "+hm.get(key)+" times");
	    }

	}
}