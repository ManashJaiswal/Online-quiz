import java.awt.event.*;
import java.awt.*;
class gate8 implements ActionListener
{
Frame f8;
Button b8;
TextField t24;
Checkbox r17,r18,r19,r20;
gate8()
{

f8=new Frame();
f8.setSize(1200,1100);
f8.setLayout(null);
f8.setVisible(true);

b8=new Button("Submit");
TextField t23=new TextField("Q5: What should @localhost represents in getConnection Url?");
CheckboxGroup a5=new CheckboxGroup();
r17=new Checkbox("Represents Sub protocall",false,a5);
r18=new Checkbox("Represents the server of Sub protocall ",false,a5);
r19=new Checkbox("Represents Code no.",false,a5);
r20=new Checkbox("Represents DB no.",false,a5);
t24=new TextField();
b8.addActionListener(this);
t23.setBounds(30,40,900,50);
r17.setBounds(30,120,200,50);
r18.setBounds(30,200,250,50);
r19.setBounds(30,280,200,50);
r20.setBounds(30,360,200,50);
t24.setBounds(30,440,900,50);
b8.setBounds(600,540,100,50);

f8.add(t23);
f8.add(r17);
f8.add(r18);
f8.add(r19);
f8.add(r20);
f8.add(b8);
b8.addActionListener(this);
}
public void actionPerformed(ActionEvent ae8)
{
if(ae8.getSource()==b8)
 {
 f8.setVisible(false);
 gate9 g9=new gate9();
}
}

}
