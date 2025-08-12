
public class SL
{
	public static void main(String[] args) {
	    int a[]={10,50,40,20,30};
	    int large=0;
	    int sl=0;
	    for(int i=0;i<a.length;i++)
	    {
	        if(a[i]>large)
	        {
	            large=a[i];
	        }
                if(a[i]>=sl && a[i]<large)
                    {
                      sl=a[i];
                    }
	        
	    }
             System.out.println(large);
		System.out.println(sl);
	   
	}
}