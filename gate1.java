import java.awt.*;
import java.awt.event.*;
class gatel implements ActionListener
{
Frame fl;
TextField t1;
Button b1;
gatel()
{
fl=new Frame();
b1=new Button("START");
t1=new TextField("GATE EXAM");
4
.lp,kooooo
fl.setLayout(null);
fl.setSize(1200,1100);
fl.setVisible(true);
t1.setBounds(450,400,150,70);
b1.setBounds(750,750,100,50);
b1.addActionListener(this);
fl.add(b1);
fl.add(t1);
}
public void actionPerformed(ActionEvent ael)
{
if(ael.getSource()==b1)
{
fl.setVisible(false);
gate2 g2=new gate2();
}

}
public static void main(String ar[])
{
gatel gl=new gatel();
}
}