
import java.awt.*; 
import java.awt.event.*;
import java.sql.*;
class gate2 implements ActionListener
{
Frame f2;
Button b2;
gate2()
{
f2=new Frame();
f2.setSize(1200,1100);
f2.setLayout(null);
f2.setVisible(true);

Label l1=new Label("NAME:");
Label l2=new Label("ROLL NO.:");
Label l3=new Label("APPLICATION NO.:");
Label l4=new Label("PASSWORD:");
Label l5=new Label("CONFIRM PASSWORD:");
Label l6=new Label("D.O.B:");

TextField t2=new TextField("DETAILS");
TextField t3=new TextField();
TextField t4=new TextField();
TextField t5=new TextField();
TextField t6=new TextField();
TextField t7=new TextField();
TextField t8=new TextField();
t6.setEchoChar('*');
t7.setEchoChar('*');
b2=new Button("NEXT>");

t2.setBounds(450,40,100,50);
l1.setBounds(30,120,150,50);
l2.setBounds(30,200,150,50);
l3.setBounds(30,280,150,50);
l4.setBounds(30,360,150,50);
l5.setBounds(30,440,150,50);
l6.setBounds(30,520,150,50);
t3.setBounds(200,120,150,50);
t4.setBounds(200,200,150,50);
t5.setBounds(200,280,150,50);
t6.setBounds(200,360,150,50);
t7.setBounds(200,440,150,50);
t8.setBounds(200,520,150,50);
b2.setBounds(500,570,100,50);

f2.add(l1);
f2.add(l2);
f2.add(l3);
f2.add(l4);
f2.add(l5);
f2.add(l6);
f2.add(b2);
f2.add(t2);
f2.add(t3);
f2.add(t4);
f2.add(t5);
f2.add(t6);
f2.add(t7);
f2.add(t8);
b2.addActionListener(this);
}
public void actionPerformed(ActionEvent ae2)
{
if(ae2.getSource()==b2)
{
f2.setVisible(false);
gate3 g3=new gate3();
}
}

}







