import javax.swing.*;
import java.awt.*;

public class MainWindow {
    CardSet cSet;
    JLabel cardLabel;
    JPanel buttonPanel;
    JButton flipButton;
    JButton nextButton;
    JComboBox dropDownSets;
    Database conn;
    JFrame window = new JFrame("flashcard");
    int cardNumber = 0;

    MainWindow(Database conn){
        this.conn = conn;
        this.cSet = conn.allSets.getFirst();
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
        this.buttonPanel.setSize(400,200);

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

        //Dropdown Sets
        IO.println("Number of Sets found in DB: " + conn.allSets.toArray().length);
        this.dropDownSets = new JComboBox<>(conn.allSets.toArray());
        this.dropDownSets.setFont(buttonFont);
        this.buttonPanel.add(dropDownSets);
        this.dropDownSets.addActionListener(l -> changeSet());



        //Add Elements to Window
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

    void changeSet(){
        int index = dropDownSets.getSelectedIndex();
        cSet = conn.allSets.get(index);
        conn.allSets.get(index).shuffle();
        this.cardLabel.setText(cSet.cards[0].getVisibleText());
    }



}
