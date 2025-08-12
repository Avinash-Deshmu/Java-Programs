class a
{
    a(int a,int b)
    {
        System.out.println(a+b);
    }
    a()
    {
        this(10,20);
        System.out.println("this is second consturctor");
    }
}
public class chain
{
    public static void main(String args[])
    {
        a abc=new a();
    }
}