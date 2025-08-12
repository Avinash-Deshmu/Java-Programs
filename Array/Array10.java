import java.util.*;
public class Array10

{
 public static void main(String x[])
 {
    Scanner sc=new Scanner(System.in);
    int a[]=new int[5];
    int k,count=0,i,dElement;
     System.out.println("Enter the 5 elements");
      for(i=0;i<a.length;i++)  //read array elements
       {
	a[i]= sc.nextInt();   
       }


      System.out.println("Array Before deletion");
      for(i=0;i<a.length;i++)
       {
	System.out.printf("%d\t",a[i]);   //print the original array 

	}


      System.out.println(" ");

      System.out.println("enter the delete Element   ");
              dElement=sc.nextInt();   //take the input  value of delete element
   


     for(i=0;i<a.length-count;i++)//outer loop for original array
       {
         if(a[i]==dElement) //cheak the a[i] is equal to given dElement
          {
             count++;
             for(k=i;k<a.length-1;k++)//inner loop for update the value 
              {
	         a[k]=a[k+1];
               }
             i--;
           }
        }


     System.out.println("Array After deletion");
     for(i=0;i<a.length-count;i++)       // this is for print the array after deletion
       {
	System.out.printf("%d\t",a[i]);

	}


     }
}