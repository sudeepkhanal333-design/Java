import java.util.Arrays;
public class arr {
    public static void largest(int a[])
    {
        Arrays.sort(a);

    int size = a.length;
    if (size<2) {
        System.out.println("Invalid");
        
    }
    else{
        System.out.println("The Second largest is : "+a[size-2]);
    }
}
    public static void main(String[] args) {
        int a[] ={1,2,3};
       largest(a);
    }
}
