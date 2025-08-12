import java.util.*;
interface Arrayoperation
{
  void performOperation(int x[]);
   
}
class Sorting implements Arrayoperation
 {
   public void performOperation(int x[])
   {
    int temp;
        for(int i=0;i<x.length;i++)
          {
           for(int j=i+1;j<x.length;j++)
             {
              if(x[j]<x[i])
                {
            	  temp=x[i];
                  x[i]=x[j];
                  x[j]=temp;
          	}
             }
    	  }
    for(int i=0;i<x.length;i++)
     {
      System.out.printf("\t%d",x[i]);
     }    System.out.println("");
 }
}
class Insertion implements Arrayoperation
{
 int no,ind;
   void setValue(int value,int index)
    {
 	  no=value;
          ind=index;
    }
   public void performOperation(int x[])
     {
       for(int i=0;i<x.length-1;i++)
         {     
      
           if(i==ind)
             {
        	x[i]=no;
        	break;
              }
      	   else
        	x[i]=x[i+1];
           
          }
       for(int i=0;i<x.length;i++)
       {
  	  System.out.printf("\t%d",x[i]);
       }System.out.println("");
  }  
}
class Deletion implements Arrayoperation
{
  int indx;
      void setIndex(int indx)
       {
	  this.indx=indx;
        }
       public void performOperation(int x[])
        {
           int temp;
          for(int i=indx;i<x.length-1;i++)
            {
  	       if(i>=indx)
                    {
 			temp=x[i];
                        x[i]=x[i+1];
                        x[i+1]=temp;
		    }
             }
          for(int i=0;i<x.length-1;i++)
            {
	      System.out.printf("%d\t",x[i]);
	    }System.out.println("");
        }
}
class Reverse implements Arrayoperation
{
   public void performOperation(int x[])
     {
        System.out.println("Reverse Array ");
	for(int i=x.length-2;i>=0;i--)
 	  {
            System.out.printf("%d\t",x[i]);
	  }
     }
}
public class AOApp
{
  public static void main(String args[])
   {
    int x[]=new int[6];
   
    Scanner sc= new Scanner(System.in);
    System.out.println("Enter the array");
     for(int i=0;i<x.length-1;i++)
     {
       x[i]=sc.nextInt();
      }
      Sorting s=new Sorting();
      s.performOperation(x);
 
     System.out.println("Enter the no and index for Insertion");
     int no=sc.nextInt();
     int ind=sc.nextInt();

    Insertion i=new Insertion();
    i.setValue(no,ind);
    i.performOperation(x);


    System.out.println("Enter the index for Deletion");
    int indx=sc.nextInt();

     Deletion d=new Deletion();
     d.setIndex(indx);
     d.performOperation(x);

    Reverse r=new Reverse();
    r.performOperation(x);
   }
}