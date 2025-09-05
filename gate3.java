import java.awt.*;
import java.awt.event.*;

class gate3 implements ActionListener
{
Frame f3;
Button b3;

gate3()
{
f3=new Frame();
f3.setSize(1200,1100);
f3.setLayout(null);
f3.setVisible(true);

TextField t9=new TextField("EXAM RULES");
TextField t10=new TextField("+1 FOR CORRECT ANS.");
TextField t11=new TextField("NO -VE MARKING");
TextField t12=new TextField("5 QUESTIONS");
TextField t13=new TextField("DURATION=20 MINS");
TextField t14=new TextField("NEXT QUES=NEXT BUTTON");

t9.setBounds(450,40,150,50);
t10.setBounds(200,200,450,50);
t11.setBounds(200,280,450,50);
t12.setBounds(200,360,450,50);
t13.setBounds(200,440,450,50);
t14.setBounds(200,520,450,50);
b3=new Button("next>");
 b3.setBounds(530,630,100,50);

f3.add(t9);
f3.add(t10);
f3.add(t11);
f3.add(t12);
f3.add(t13);
f3.add(t14);
f3.add(b3);
b3.addActionListener(this);
}
public void actionPerformed(ActionEvent ae3)
{
if(ae3.getSource()==b3)
{
f3.setVisible(false);
gate4 g4=new gate4();
}
}

}
 