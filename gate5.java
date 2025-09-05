import java.awt.event.*;
import java.awt.*;
class gate5 implements ActionListener
{
Frame f5;
Button b5;
TextField t18;
Checkbox r5,r6,r7,r8;
gate5()
{
f5=new Frame();
f5.setSize(1200,1100);
f5.setLayout(null);
f5.setVisible(true);

b5=new Button("next>");
TextField t17=new TextField("Q2:- As you grow older, an injury to your _________ may take longer to _________.");
CheckboxGroup a2=new CheckboxGroup();
r5=new Checkbox("HEEL/HEEL",false,a2);
r6=new Checkbox("HEAL/HEEL",false,a2);
r7=new Checkbox("HEAL/HEAL",false,a2);
r8=new Checkbox("HEEL/HEAL",false,a2);
t18=new TextField();

t17.setBounds(30,40,900,50);
r5.setBounds(30,120,200,50);
r6.setBounds(30,200,200,50);
r7.setBounds(30,280,200,50);
r8.setBounds(30,360,200,50);
t18.setBounds(30,440,900,50);
b5.setBounds(600,540,100,50);

f5.add(t17);
f5.add(r8);
f5.add(r7);
f5.add(r6);
f5.add(r5);
f5.add(b5);
b5.addActionListener(this);
}
public void actionPerformed(ActionEvent ae5)
{
if(ae5.getSource()==b5)
{
f5.setVisible(false);
gate6 g6=new gate6();
}
}

}
