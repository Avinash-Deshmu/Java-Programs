import java.util.*;
class ArrayFeq
{
 Scanner sc=new Scanner(System.in);
 int a[];
 void setArray(int arr[])
 {
  a=arr;
 }
 void countFeqCount()
 {
  System.out.println("Enter the value of index");
  int p=sc.nextInt();
  System.out.println("enter the value of element");
  int no=sc.nextInt();
  for(int i=a.length-1;i>p;i--)
   {
    a[i]=a[i-1];
   }
   a[p]=no;
  System.out.println("After the Insertion ");
   for(int i=0;i<a.length;i++)
   {
    System.out.println(a[i]);
   }
 }
}
public class ArrayFeqcount8
{
 public static void main(String args[])
  {
   Scanner sc=new Scanner(System.in);
   int a[]=new int[6];
   System.out.println("Enter the 5 elements in array");
   for(int i=0;i<a.length-1;i++)
   {
    a[i]=sc.nextInt();
   }
   ArrayFeq In=new ArrayFeq();
   In.setArray(a);
   In.countFeqCount();
   }
}