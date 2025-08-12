public class Intersection
{
 public static void main(String args[])
 {
  int a[]=new int[]{1,1, 2, 2,4};
  int b[]=new int[]{1,2, 2,2,4,4};

  boolean visited[]=new boolean[b.length];
for(int i=0;i<visited.length;i++)
 {
   System.out.println(visited[i]);
  }

   for(int i=0;i<a.length;i++)
   {
    for(int j=0;j<b.length;j++)
      {
        if(a[i]==b[j] && visited[j]==false)
        {
         System.out.printf("%d\t",a[i]);
         visited[j]=true;
         
        }
      }
   }
 
 }
}