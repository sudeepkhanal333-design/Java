class sum {
    public void add(int a) {
        System.out.print(a);
    }

    public void add(int a, int b) {
        System.out.print(a + b);
    }

    public static void main() {
        sum s = new sum();
        s.add(10);
        s.add(10, 20);
    }

}