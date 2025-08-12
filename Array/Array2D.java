import java.util.*;
public class Array2D
{
 public static void main(String args[])
 {
  int a[][]= new int[3][3];
  int sum=0;
   Scanner sc= new Scanner(System.in);
   System.out.println("enter the 9 array elements");
   
  for(int i=0;i<a.length;i++)
   {
    for(int j=0;j<a[i].length;j++)
      {
     a[i][j]= sc.nextInt();
   
      } 
    } 
    for(int i=0;i<a.length;i++)
     {
       for(int j=0;j<a[i].length;j++)
       {
         System.out.printf("%d\t",a[i][j]);
         sum= sum+a[i][j];  
         }  
         System.out.printf("=%d\n", sum);
      }
 }
}
