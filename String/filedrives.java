// Q1. Write a program to store data in file using FileOutputStream?

import java.io.*;
public class filedrives
{
 public static void main(String args[])
 {
  File drives[]=File.listRoots();
  for(int i=0;i<drives.length;i++)
  {
  System.out.print(drives[i]+"\t");
   long totalspace=drives[i].getTotalSpace();
 System.out.println(totalspace/1073741824);
  }
  
 }
}