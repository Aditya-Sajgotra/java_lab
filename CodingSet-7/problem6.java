import java.awt.*;
import java.awt.event.*;

public class problem6{
    public static class Form extends Frame{
        Form(){
            Frame f = new Frame();
            f.setSize(400,200);
            f.setLayout(new GridLayout(4,2));
            f.setVisible(true);

            Label l1 = new Label("username");
            Label l2 = new Label("password");

            TextField t1 = new TextField();
            TextField t2 = new TextField();
            
            Button b1 = new Button("Login");
            Button b2 = new Button("Forget");

            f.add(l1);
            f.add(t1);
            f.add(l2);
            f.add(t2);
            f.add(b1);
            f.add(b2);

            b1.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e){
                        if (t1.getText().equals("admin") && t2.getText().equals("1234")) {
                            Frame f2 = new Frame();
                            f2.setSize(300,100);
                            Label l3 = new Label("Login successful");
                            f.setVisible(false);
                            f2.setVisible(true);
                            f2.add(l3);
                        }
                        else{
                            Frame f2 = new Frame();
                            f2.setSize(300,100);
                            Label l3 = new Label("Login not successful");
                            f.setVisible(false);
                            f2.setVisible(true);
                            f2.add(l3);
                        }
                    }
            });


        }
    }
    public static void main(String[] args) {
        new Form();
    }
}