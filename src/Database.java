import java.sql.*;
import java.util.ArrayList;

public class Database {
ArrayList<CardSet> allSets = new ArrayList<>();



    //constructor
    Database(){
    connect();

    }


    void connect(){
        String url = "jdbc:sqlite:flashcards.db";

        try (Connection conn = DriverManager.getConnection(url)) {
            if (conn != null) {
                IO.println("Connected to the database");
                this.allSets =  getData(conn);
            }
        } catch (SQLException e) {
            IO.println("Error: " + e.getMessage());
        }

    }

    ArrayList<CardSet> getData(Connection conn) throws SQLException {
        ArrayList<CardSet> listOfSets = new ArrayList<>();
        //Get all card sets
        String queryCardSets = "SELECT ID, NAME FROM CARD_SET";
        try (PreparedStatement st = conn.prepareStatement(queryCardSets);
             ResultSet rsCardSet = st.executeQuery()) {

            //loop through sets
            while (rsCardSet.next()){

                //count sets
                int size = 0;
                int setId = rsCardSet.getInt("id");
                String selectCount = "SELECT COUNT(*) AS COUNT FROM card WHERE set_id = ?";
                try (PreparedStatement stSelectCount = conn.prepareStatement(selectCount)) {
                    stSelectCount.setInt(1, setId);
                    try (ResultSet rsSize = stSelectCount.executeQuery()) {
                        if (rsSize.next()){size = rsSize.getInt("COUNT");}
                    }
                }

                //get cards from current set
                String queryCards = "SELECT id, question, answer FROM card WHERE set_id = ? ORDER BY position";
                try (PreparedStatement stCards = conn.prepareStatement( queryCards)) {
                    stCards.setInt(1, setId);
                    try (ResultSet rsCards = stCards.executeQuery()) {

                        //Write cards to array
                        Card[] cardArray = new Card[size];
                        int arrayIndex = 0;
                        while (rsCards.next()){
                            cardArray[arrayIndex] = new Card(rsCards.getInt("id"), rsCards.getString("question"), rsCards.getString("answer"));
                            arrayIndex++;
                        }
                        //CardSet erstellen
                        CardSet newSet = new CardSet(rsCardSet.getString("name"), cardArray);
                        listOfSets.add(newSet);
                    }
                }
            }
        }
        return listOfSets;
    }


}
