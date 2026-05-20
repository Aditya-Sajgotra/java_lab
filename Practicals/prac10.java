import java.awt.*;
import java.awt.event.*;

class My extends Frame {
    My() {
        Frame f = new Frame();
        f.setLayout(new FlowLayout());
        f.setSize(400,400);
        Button b = new Button("+1");
        Label a = new Label("0");

        f.add(a);
        f.add(b);

        b.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Integer num = Integer.parseInt(a.getText());
                num++;
                a.setText(Integer.toString(num));
            }
        });
        f.setVisible(true);
    }
}

public class prac10 {
    public static void main(String[] args) {
        new My();
    }
}
