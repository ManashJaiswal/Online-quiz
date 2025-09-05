import java.awt.*;
import java.awt.event.*;


class project implements ActionListener {
Frame f1;
TextField t1;
Button b1;
 
project()
{
f1=new Frame();
b1=new Button("START");
t1=new TextField("GATE EXAM");
}

void input()
{
f1.setLayout(null);
f1.setSize(1200,1100);
f1.setVisible(true);
t1.setBounds(450,400,150,70);
b1.setBounds(750,750,100,50);
b1.addActionListener(this);
f1.add(b1);
f1.add(t1);
}
public void actionPerformed(ActionEvent ae1)
{
if(ae1.getSource()==b1)
{
Frame f2=new Frame();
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

Button b2=new Button("NEXT>");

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

if(ae1.getSource()==b2)
{
Frame f3=new Frame();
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
t10.setBounds(200,150,450,50);
t11.setBounds(200,280,450,50);
t12.setBounds(200,360,450,50);
t13.setBounds(200,440,450,50);
t14.setBounds(200,520,450,50);

Button b3=new Button("next>");
 b3.setBounds(530,570,100,50);

f3.add(t9);
f3.add(t10);
f3.add(t11);
f3.add(t12);
f3.add(t13);
f3.add(t14);
f3.add(b3);
b3.addActionListener(this);
 
if(ae1.getSource()==b3)
{
Frame f4=new Frame();
f4.setSize(1200,1100);
f4.setLayout(null);
f4.setVisible(true);

Button b4=new Button("next>");
TextField t15=new TextField("Q1:- THE___IS TOO HIGH FOR IT TO BE CONSIDERED___.");
CheckboxGroup a1=new CheckboxGroup();
Checkbox r1=new Checkbox("FAIR/FARE",false,a1);
Checkbox r2=new Checkbox("FAER/FAIR",false,a1);
Checkbox r3=new Checkbox("FARE/FARE",false,a1);
Checkbox r4=new Checkbox("FARE/FAIR",false,a1);
 TextField t16=new TextField();

t15.setBounds(30,40,900,50);
r1.setBounds(30,120,200,50);
r2.setBounds(30,200,200,50);
r3.setBounds(30,280,200,50);
r4.setBounds(30,360,200,50);
t16.setBounds(30,440,900,50);
b4.setBounds(600,540,100,50);

f4.add(t15);
f4.add(t16);
f4.add(r1);
f4.add(r2);
f4.add(r3);
f4.add(r4);
f4.add(b4);

if(ae1.getSource()==r4)
{
t16.setText("CORRECT ANSWER");
}
else if(ae1.getSource()!=r4)
{
t16.setText("WRONG ANSWER");
}
b4.addActionListener(this);
if(ae1.getSource()==b4)
{
Frame f5=new Frame();
f5.setSize(1200,1100);
f5.setLayout(null);
f5.setVisible(true);

Button b5=new Button("next>");
TextField t17=new TextField("Q2:- As you grow older, an injury to your _________ may take longer to _________.");
CheckboxGroup a2=new CheckboxGroup();
Checkbox r5=new Checkbox("HEEL/HEEL",false,a2);
Checkbox r6=new Checkbox("HEAL/HEEL",false,a2);
Checkbox r7=new Checkbox("HEAL/HEAL",false,a2);
Checkbox r8=new Checkbox("HEEL/HEAL",false,a2);
 TextField t18=new TextField();

t17.setBounds(30,40,900,50);
r5.setBounds(30,120,200,50);
r6.setBounds(30,200,200,50);
r7.setBounds(30,280,200,50);
r8.setBounds(30,360,200,50);
t18.setBounds(30,440,900,50);
b5.setBounds(600,540,100,50);

f5.add(t17);
f5.add(t18);
f5.add(r8);
f5.add(r7);
f5.add(r6);
f5.add(r5);
f5.add(b5);

if(ae1.getSource()==r8)
{
t18.setText("CORRECT ANSWER");
}
else if(ae1.getSource()!=r8)
{
t18.setText("WRONG ANSWER");
}
b5.addActionListener(this);

if(ae1.getSource()==b5)
{
Frame f6=new Frame();
f6.setSize(1200,1100);
f6.setLayout(null);
f6.setVisible(true);

Button b6=new Button("submit");
TextField t19=new TextField("Q3:- As you grow older, an injury to your _________ may take longer to _________.");
CheckboxGroup a3=new CheckboxGroup();
Checkbox r9=new Checkbox("HEEL/HEEL",false,a3);
Checkbox r10=new Checkbox("HEAL/HEEL",false,a3);
Checkbox r11=new Checkbox("HEAL/HEAL",false,a3);
Checkbox r12=new Checkbox("HEEL/HEAL",false,a3);
 TextField t20=new TextField();

t19.setBounds(30,40,900,50);
r9.setBounds(30,120,200,50);
r10.setBounds(30,200,200,50);
r11.setBounds(30,280,200,50);
r12.setBounds(30,360,200,50);
t20.setBounds(30,440,900,50);
b6.setBounds(600,540,100,50);

f6.add(t19);
f6.add(t20);
f6.add(r9);
f6.add(r10);
f6.add(r11);
f6.add(r12);
f6.add(b6);

if(ae1.getSource()==r8)
{
t18.setText("CORRECT ANSWER");
}
else if(ae1.getSource()!=r8)
{
t20.setText("WRONG ANSWER");
}

} 
}

}

}

}

}
public static void main(String ar[])
{
project p1=new project();
p1.input();
}

}