public class Array7p
{
 public static void main(String args[])
  {
   int a[]= new int[]{10,20,30,10, 20, 50, 30 ,10, 30, 10 };
  int i=0;
   int sdigit=a[i];
    
        
     for(i=0;i<=a.length;i++)
       {
           int count=0;
        for(int j=0;j<a.length;j++)
           {
             if(a[i]==a[j])
               {
                count++;
               }
            } System.out.print(a[i]+"="+count+"\t");
            
       }

  }
}
   
 