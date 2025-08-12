class Student
{
 private int id,totalfees,disfees,APaidfees;
 private String name;
 private float per;
 public void setid(int id)
 {
  this.id=id;
 }
 public  int getid()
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
 public void setper(float per)
 {
  this.per=per;
 }
 public float getper()
 { 
  return per;
 }
 public void settotalfees(int totalfees)
 {
  this.totalfees=totalfees;
 }
 public  int gettotalfees()
 {
  return totalfees;
 }
public void setdisfees(int disfees)
 {
  this.disfees=disfees;
 }
 public  int getdisfees()
 {
  return disfees;
 }
 public void setAPaidfees(int APaidfees)
 {
  this.APaidfees=APaidfees;
 }
 public  int getAPaidfees()
 {
  return APaidfees;
 }
}
class DiscountFees
{
   Student student;
   int dis,paidfees;
   public void setStudent(Student std)
    {
     student=std;
    }
    public void checkDisEligibility(int per)
     {
      if(per>60)
       {
        dis=student.gettotalfees()*30/100;
       }
      paidfees=student.gettotalfees()-dis;
     }
    public void show()
     {
      System.out.println("Student id ="+student.getid());
      System.out.println("Student name ="+student.getname());
      System.out.println("Student per ="+student.getper());
      System.out.println(" total fees ="+student.gettotalfees());
      System.out.println("discount fees ="+dis);
      System.out.println("Actual fees paid ="+paidfees);
     }
}
public class StudentDiscountApp10
{
 public static void main(String args[])
 {
  Student s1=new Student();
  s1.setid(101);
  s1.setname("avinsh");
  s1.setper(85.20f);
  s1.settotalfees(30000);
  
   DiscountFees d= new DiscountFees();
   d.setStudent(s1);
   d.checkDisEligibility((int)s1.getper());
   d.show();
 }
}