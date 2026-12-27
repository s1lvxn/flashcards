import javax.swing.*;
import java.awt.*;

public class MainWindow {
    JFrame window = new JFrame("flashcard");


    MainWindow(){

        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setSize(600,600);
        addElements();
        window.setVisible(true);
    }

    void addElements(){
        JLabel cardLabel = new JLabel("Label Text");
        cardLabel.setHorizontalAlignment(SwingConstants.CENTER);
        window.add(cardLabel, BorderLayout.CENTER);



    }

}
