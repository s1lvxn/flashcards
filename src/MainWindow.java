import javax.swing.*;
import java.awt.*;

public class MainWindow {
    CardSet cSet;
    JLabel cardLabel;
    JPanel buttonPanel;
    JButton flipButton;
    JButton nextButton;
    JFrame window = new JFrame("flashcard");
    int cardNumber = 0;

    MainWindow(CardSet cards){
        this.cSet = cards;
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setSize(600,600);
        addElements();
        window.setVisible(true);
    }

    void addElements(){
        Font buttonFont = new Font(Font.SANS_SERIF, Font.PLAIN, 34);
        Font textFont = new Font(Font.SANS_SERIF, Font.PLAIN, 40);

        //Card Label
        this.cardLabel = new JLabel(cSet.cards[cardNumber].getVisibleText());
        this.cardLabel.setFont(textFont);
        this.cardLabel.setHorizontalAlignment(SwingConstants.CENTER);
        this.window.add(cardLabel, BorderLayout.CENTER);

        //Button Panel
        this.buttonPanel = new JPanel();
        this.buttonPanel.setSize(100,100);

        //Flip Button
        this.flipButton = new JButton("Flip");
        this.flipButton.setFont(buttonFont);
        this.buttonPanel.add(flipButton);
        this.flipButton.addActionListener(l -> flipCardButton());

        //Next Button
        this.nextButton = new JButton("Next");
        this.nextButton.setFont(buttonFont);
        this.buttonPanel.add(nextButton);
        this.nextButton.addActionListener(l -> nextCardButton());


        this.window.add(buttonPanel, BorderLayout.SOUTH);
    }

    void flipCardButton(){
        cSet.cards[cardNumber].flipCard();
        this.cardLabel.setText(cSet.cards[cardNumber].getVisibleText());
    }

    void nextCardButton(){
        cardNumber++;
        this.cardLabel.setText(cSet.cards[cardNumber].getVisibleText());
    }



}
