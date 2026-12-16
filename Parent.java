public class Parent 
{
    public void m1()
    {
        System.out.println("m1");
    }
    
}
class child extends parent
{
    public void m1()
    {
        System.out.println("m1-child");
    }
    public void m2()
    {
        m1();
        super.m1();
    }
    public static void main(String[] args) 
    {
        child c=new child();
        c.m2();
        
    }
}
