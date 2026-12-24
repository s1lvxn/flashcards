public class CardSet {
    String name;
    Card[] cards;

    CardSet(String name, Card[] cards){
        this.name =  name;
        this.cards = cards;
    }

    public String toString() {
        String result = "Set: " + name + "\n--------------------\n";
        for (int i = 0; i < cards.length; i++) {
            result += cards[i].toString() +"\n--------------------\n";
        }
        return  result;
    }
}
