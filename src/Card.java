public class Card {
    int cardID;
    String question;
    String answer;
    boolean showingQuestion;

    Card(int cardID, String question, String answer){
        this.cardID = cardID;
        this.question = question;
        this.answer = answer;
        this.showingQuestion = true;
    }

    public String toString(){
        return "ID: " + cardID + "\nQuestion: " + question + "\nAnswer: " + answer;
    }

    String getVisibleText(){
        if (showingQuestion) return this.question;
        else return this.answer;
    }

     void flipCard(){
        showingQuestion = !showingQuestion;
     }

}
