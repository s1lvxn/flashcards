void main() {


    Card[] mycards = new Card[3];
    mycards[0] = new Card(1,"Hallo Welt", "Hello World");
    mycards[1] = new Card(2,"Deutsch", "German");
    mycards[2] = new Card(3, "Englisch", "English");

    CardSet mySet = new CardSet("DE-EN", mycards);

    IO.println(mycards[0].getVisibleText());
    IO.println("--------------------");
    mycards[0].flipCard();
    IO.println(mycards[0].getVisibleText());

}
