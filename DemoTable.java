import javax.swing.*;
class DemoTable extends JFrame
{
    public DemoTable()
    {
        JLabel l=new JLabel("Employee");
        l.setBounds(40,40,60,30);
        String col[]={"ID","NAME","ADDRESS"};
        String data[][]={{"1","RAM","GAINDAKOT"},{"2","SHYAM","KATHMANDU"},{"3","SITA","POKHARA"}};
        JTable jt=new JTable(data,col);
        JScrollPane  sp=new JScrollPane(jt);
        sp.setBounds(40,80,300,200);
        add(sp); add(l);
        setSize(350,450);
        setVisible(true);
        setLayout(null);
        setDefaultCloseOperation(JFrame .EXIT_ON_CLOSE);
    }
    public static void main(String[]args)
    {
        new DemoTable();
    }
}