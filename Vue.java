import java.awt.*;
import javax.swing.*;
public class Vue extends JFrame{
    JTextField nombre;
    JButton Bt1= new JButton("1");
    JButton Bt2= new JButton("2");
    JButton Bt3= new JButton("3");
    JButton Bt4= new JButton("4");
    JButton Bt5= new JButton("5");
    JButton Bt6= new JButton("6");
    JButton Bt7= new JButton("7");
    JButton Bt8= new JButton("8");
    JButton Bt9= new JButton("9");
    JButton Bt0= new JButton("0");
    JButton Bt10= new JButton(".");
    JButton Bt11= new JButton("+");
    JButton Bt12= new JButton("-");
    JButton Bt13= new JButton("*");
    JButton Bt14= new JButton("/");
    JButton Bt15= new JButton("=");
    JButton Bt16= new JButton("C");
    public Vue(){
        this.setTitle("Calculette");
     this.getContentPane().setLayout(new BorderLayout());
        nombre= new JTextField();
        nombre.setHorizontalAlignment(JTextField.RIGHT);
        JPanel button = new JPanel();
        button.setLayout(new GridLayout(4,3));
        button.add(Bt1); 
        button.add(Bt2);
        button.add(Bt3);
        button.add(Bt4);
        button.add(Bt5);
        button.add(Bt6);
        button.add(Bt7);
        button.add(Bt8);
        button.add(Bt9);
        button.add(Bt0);
        button.add(Bt10);
        button.add(Bt15);
        JPanel act = new JPanel();
        act.setLayout(new GridLayout(5,1));
        act.add(Bt16);
        act.add(Bt11);
        act.add(Bt12);
        act.add(Bt13);
        act.add(Bt14);
        Bt16.setForeground(Color.red);
        this.getContentPane().add(nombre, BorderLayout.NORTH);
        this.getContentPane().add(button, BorderLayout.CENTER);
        this.getContentPane().add(act, BorderLayout.EAST);
        

    }

}