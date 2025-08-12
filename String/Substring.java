public class Substring
{
 public static void main(String args[])
 {
  String s="102100211";
  
 int n=3;
  int k=s.length()-3;
  while(k>0)
  {  
  
   for(int i=0;i<s.length()-1;i++)
   {
     String s1="";
     int c1=0,c2=0,c3=0;
     for(int j=i;j<i+n && j<s.length();j++)
     {
       if(s.charAt(j)=='0')
          c1++;
   
       else if(s.charAt(j)=='1')
           c2++;
       
        else if(s.charAt(j)=='2')
            c3++;
           

	s1=s1+s.charAt(j);
        
     }
     if(c1==c2 && c2==c3)
      System.out.println(s1);
    
   }
    n++;
    k--;
    
  } 
 }
}