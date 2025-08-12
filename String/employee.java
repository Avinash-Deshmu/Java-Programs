import java.util.*;
class emp
{
 private int id,sal;
 private String name;
 
   public void setid(int id)
    {
      this.id=id;
    }
   public int getid()
   {
    return id;
   }
   public void setname(String name)
   {
     this.name=name;
   }
   public String getname()
   {
    return name;
   }
   public void setsal(int sal)
   {
    this.sal=sal;
   }
   public int getsal()
   {
    return sal;
   }
}
public class employee
{
  public static void main(String args[])
   {
   int id;
   String name;
    int sal;
    Scanner sc= new Scanner(System.in);
     emp e[]=new emp[4]; 
      for(int i=0;i<e.length;i++)
       {
         System.out.println("eter the details of "+(i+1)+"employee");
          e[i]=new emp();
          id=sc.nextInt();
          sc.nextLine();
          name=sc.nextLine();
          sal=sc.nextInt();
          
          e[i].setid(id);
          e[i].setname(name);
          e[i].setsal(sal);
        
         
       }
    for(int i=0;i<e.length;i++)
     {
              System.out.println("id:"+e[i].getid()+"name:"+e[i].getname()+"sal:"+e[i].getsal());

     }


       System.out.println(" 1.add employee details \t 2.View employee details\t 3.sort All employee data by using its id \t  4.search employee by name");
 	 int cno=sc.nextInt();
   switch(cno)
{
      case 1 :
         
         for(int i=0;i<e.length;i++)
        {
         System.out.println("eter the details of "+(i+1)+"employee");
          e[i]=new emp();
          id=sc.nextInt();
          sc.nextLine();
          name=sc.nextLine();
          sal=sc.nextInt();
          
          e[i].setid(id);
          e[i].setname(name);
          e[i].setsal(sal);
       }
      for(int i=0;i<e.length;i++)
           {
               System.out.println("id:"+e[i].getid()+"\tname:"+e[i].getname()+"\tsal:"+e[i].getsal());
           }

       break;
    
     case 2:
          for(int i=0;i<e.length;i++)
           {
              System.out.println("id:"+e[i].getid()+"name:"+e[i].getname()+"sal:"+e[i].getsal());
           }
        break;
      case 3:
       for(int i=0;i<e.length;i++)
         {
          for(int j=i+1;j<e.length;j++)
           {
             if(e[i].getid()>e[j].getid())
             {
                  emp temp=e[i];
                   e[i]=e[j];
                   e[j]=temp; 
             }            
	   }   
         }
     for(int i=0;i<e.length;i++)
           {
               System.out.println("id:"+e[i].getid()+"\tname:"+e[i].getname()+"\tsal:"+e[i].getsal());
           }
       break;

   case 4:
        System.out.println("Enter the name of emplyee");
         sc.nextLine();
         String na=sc.nextLine();
        for(int i=0;i<e.length;i++)
         {
           int a=e[i].getname().compareTo(na);
          if(e[i].getname().equals(na))
           {
              System.out.println("id:"+e[i].getid()+"\tname:"+e[i].getname()+"\tsal:"+e[i].getsal());
           }
          else
             System.out.println("Employee is not present");
           
          }
         break;

 }    

    
   }
}