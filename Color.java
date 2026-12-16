class parent
{
    String color="white";
}
class child extends parent
{
    String color="Red";
    public void display()
    {
        System.out.println("Color");
        System.out.println(super.color);
    }
    public static void main(String[] args) 
    {
        child C = new child();
        C.display();
    }
}
