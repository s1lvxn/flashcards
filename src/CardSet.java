import java.util.Random;

public class CardSet {
    String name;
    Card[] cards;

    CardSet(String name, Card[] cards){
        this.name =  name;
        this.cards = cards;
    }

    public String toString() {
        return name;
    }


    void shuffle(){
        Random random = new Random();
        for (int i = 0; i < cards.length; i++) {
            int randomVal = i + random.nextInt(cards.length-i);
            Card tempCard = cards[randomVal];
            cards[randomVal] = cards[i];
            cards[i] = tempCard;
        }
    }

}
