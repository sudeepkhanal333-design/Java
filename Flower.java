public class Flower {
    public Flower()
    {
        System.out.println("Flower bloom");
    }
}
class Rose extends Flower
{
    public Rose()
    {
        super();
        System.out.println("Rose-bloom");
    }
    public static void main(String[] args)
     {
        new Rose();
    }
}
