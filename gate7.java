import java.awt.event.*;
import java.awt.*;
class gate7 implements ActionListener
{
Frame f7;
Button b7;
TextField t22;
Checkbox r13,r14,r15,r16;
gate7()
{

f7=new Frame();
f7.setSize(1200,1100);
f7.setLayout(null);
f7.setVisible(true);

b7=new Button("next>");
TextField t21=new TextField("Q4:-who is the father of JAVA ?   ");
CheckboxGroup a4=new CheckboxGroup();
r13=new Checkbox("DENNIS RITCHIE",false,a4);
r14=new Checkbox("JAMES GOSLING",false,a4);
r15=new Checkbox("GUIDO VAN ROSSUM",false,a4);
r16=new Checkbox("RASMUS LERDORF",false,a4);
t22=new TextField();
b7.addActionListener(this);
t21.setBounds(30,40,900,50);
r13.setBounds(30,120,200,50);
r14.setBounds(30,200,200,50);
r15.setBounds(30,280,200,50);
r16.setBounds(30,360,200,50);
t22.setBounds(30,440,900,50);
b7.setBounds(600,540,100,50);

f7.add(t21);
f7.add(r13);
f7.add(r14);
f7.add(r15);
f7.add(r16);
f7.add(b7);
}
public void actionPerformed(ActionEvent ae7)
{
if(ae7.getSource()==b7)
{
f7.setVisible(false);
gate8 g8=new gate8();
}
}

}
