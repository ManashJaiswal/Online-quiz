import java.awt.*;
import java.awt.event.*;
class gate4 implements ActionListener
{
Frame f4;
Button b4;
TextField t16;
Checkbox r1,r2,r3,r4;
gate4()
{
f4=new Frame();
f4.setSize(1200,1100);
f4.setLayout(null);
f4.setVisible(true);

b4=new Button("next>");
TextField t15=new TextField("Q1:- THE___IS TOO HIGH FOR IT TO BE CONSIDERED___.");
CheckboxGroup a1=new CheckboxGroup();
r1=new Checkbox("FAIR/FARE",false,a1);
r2=new Checkbox("FAER/FAIR",false,a1);
r3=new Checkbox("FARE/FARE",false,a1);
r4=new Checkbox("FARE/FAIR",false,a1);
t16=new TextField();

t15.setBounds(30,40,900,50);
r1.setBounds(30,120,200,50);
r2.setBounds(30,200,200,50);
r3.setBounds(30,280,200,50);
r4.setBounds(30,360,200,50);
t16.setBounds(30,440,900,50);
b4.setBounds(600,540,100,50);

f4.add(t15);

f4.add(r1);
f4.add(r2);
f4.add(r3);
f4.add(r4);
f4.add(b4);
b4.addActionListener(this);
}
public void actionPerformed(ActionEvent ae4)
{

if(ae4.getSource()==b4)
{
f4.setVisible(false);
gate5 g5=new gate5();
}
}

}