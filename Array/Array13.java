public class Array13
{
 public static void main(String args[])
 {
  int a[]= new int[]{4,8,4,6,7,4,4,8};
  int i,j;
  int temp;
  for(i=0;i<a.length;i++)
   {
     
    for(j=i+1;j<a.length;j++)
     {
      if(a[i]>a[j])
       {
	temp=a[i];
	a[i]=a[j];
	a[j]=temp;
	}
     }
   }
      int count=1;
    for(i=0;i<a.length;i++)
     {
      if(a[i]==a.length-1)
       {
        System.out.println(a[i]+"--"+count+"times");
	}
        else if(a[i]==a[i+1])
 	 {
	  count++;
           
          }
	else
        {
           count=1;
	 }
	
      }
           if(count/2==a[i])
               System.out.printf("the majority element is%d",a[i]);
             else
              System.out.println("There are no majority element");
   }
}

      