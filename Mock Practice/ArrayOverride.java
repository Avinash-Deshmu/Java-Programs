import java.util.*;
class ArrayParent
{
  int arr[];
  public void setValue(int arr[])
    {
     this.arr= arr;
    }
  public void arrangeSeq()
   {
    for(int i=0;i<arr.length;i++)
      {
        System.out.printf("%d\t",arr[i]);
      }
   }
}
class ArrangeAscendingOrder extends ArrayParent
{
 public void arrangeSeq()
  {
    int temp=0;
    for(int i=0;i<arr.length;i++)
     {
      for(int j=i+1;j<arr.length;j++)
        {
          if(arr[i]>arr[j])
            {
                 temp=arr[i];
                 arr[i]=arr[j];
                 arr[j]=temp;
            }
        }
     }
    for(int i=0;i<arr.length;i++)
      {
       System.out.printf("%d\t",arr[i]);
      }
   }
}
class ReverseArray extends ArrayParent
{
 public void arrangeSeq()
   {
     for(int i=arr.length-1;i>=0;i--)
        {
         System.out.printf("%d\t",arr[i]);
        }
    }
}
public class ArrayOverride
{
 public static void main(String args[])
 {
    Scanner sc= new Scanner(System.in);
    int arr[]= new int[5];
    System.out.println("enter the Array elements");
    for(int i=0;i<arr.length;i++)
     { 
      arr[i]=sc.nextInt();
     }
    
    ArrayParent ap= new ArrayParent();
    ap.setValue(arr);
    System.out.println("Original Array:");
    ap.arrangeSeq();
    
   ArrangeAscendingOrder asc=new ArrangeAscendingOrder();
   asc.setValue(arr);
   System.out.println("\nSorted in Ascending Order:");
   asc.arrangeSeq();
  
    ReverseArray ra= new ReverseArray();
    ra.setValue(arr);
    System.out.println("\nReversed Array:");
    ra.arrangeSeq();
    
   }
}