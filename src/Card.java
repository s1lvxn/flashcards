public class Card {
    int cardID;
    String question;
    String answer;

    Card(int cardID, String question, String answer){
        this.cardID = cardID;
        this.question = question;
        this.answer = answer;
    }

    public String toString(){
        return "ID: " + cardID + "\nQuestion: " + question + "\nAnswer: " + answer;
    }

}
