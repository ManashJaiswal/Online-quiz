import java.awt.*;
import java.awt.event.*;
class gate9 implements ActionListener 
{
Label Lsc;
Frame f9;
TextArea Tsc;

gate9()
{
 Lsc=new Label("Score");
 f9=new Frame();
 Tsc=new TextArea();
 f9.add(Lsc);
 f9.add(Tsc);
 Lsc.setBounds(450,380,700,150);
 Tsc.setBounds(450,500,250,50);
 f9.setVisible(true);
 f9.setSize(1200,1100);
 f9.setLayout(null);
}
public void actionPerformed(ActionEvent ae9)
 {
 }
}
