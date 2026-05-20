import java.awt.*;
import java.awt.event.*;

public class problem7 {
    public static class counter extends Frame{
        counter(){
            Frame f1 = new Frame();
        f1.setSize(400,300);
        f1.setLayout(new GridLayout(1,1));
        f1.setVisible(true);
        Label l1 = new Label("0");
        Button b1 = new Button("Click");
        f1.add(l1);
        f1.add(b1);
        b1.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                String text = l1.getText();
                int num = Integer.parseInt(text)  +1;
                l1.setText(Integer.toString(num));
            }
        });
        }
    }
    public static void main(){
        new counter();
    }
}
