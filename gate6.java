import java.awt.event.*;
import java.awt.*;
class gate6 implements ActionListener
{
Frame f6;
Button b6;
TextField t20;
Checkbox r9,r10,r11,r12;
gate6()
{

f6=new Frame();
f6.setSize(1200,1100);
f6.setLayout(null);
f6.setVisible(true);

b6=new Button("next>");
TextField t19=new TextField("Q3:- Name of JAVA 4 Faculty in Summer Training 2k23");
CheckboxGroup a3=new CheckboxGroup();
r9=new Checkbox("Dk",false,a3);
r10=new Checkbox("Deelip kumar",false,a3);
r11=new Checkbox("Dilip kumar",false,a3);
r12=new Checkbox("Dilip",false,a3);
t20=new TextField();

t19.setBounds(30,40,900,50);
r9.setBounds(30,120,200,50);
r10.setBounds(30,200,200,50);
r11.setBounds(30,280,200,50);
r12.setBounds(30,360,200,50);
t20.setBounds(30,440,900,50);
b6.setBounds(600,540,100,50);
b6.addActionListener(this);
f6.add(t19);

f6.add(r9);
f6.add(r10);
f6.add(r11);
f6.add(r12);
f6.add(b6);
}
public void actionPerformed(ActionEvent ae6)
{

if(ae6.getSource()==b6)
{ 
f6.setVisible(false);
gate7 g7=new gate7();
}
}
}
