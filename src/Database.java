import java.sql.*;

public class Database {





    Database(){
    connect();

    }

    void connect(){
        String url = "jdbc:sqlite:flashcards.db";

        try (Connection conn = DriverManager.getConnection(url)) {
            if (conn != null) {
                IO.println("Connected to the database");
                getData(conn);
            }
        } catch (SQLException e) {
            IO.println("Error: " + e.getMessage());
        }

    }

    void getData(Connection conn) throws SQLException {
        //Get all card sets
        String queryCardSets = "SELECT ID, NAME FROM CARD_SET";
        PreparedStatement st = conn.prepareStatement(queryCardSets);
        ResultSet rsCardSet = st.executeQuery(queryCardSets);

        //loop through sets
        while (rsCardSet.next()){
            String setName = rsCardSet.getString("name");

            //count sets
            int setId = rsCardSet.getInt("id");
            String selectCount = "SELECT COUNT(*) FROM card AS COUNT WHERE set_id = ?";
            PreparedStatement stSelectCount = conn.prepareStatement(selectCount);
            stSelectCount.setInt(1, setId);
            ResultSet rsSize = stSelectCount.executeQuery();
            int size = rsSize.getInt("COUNT");

            //get cards from current set
            String queryCards = "SELECT id, question, answer FROM card WHERE set_id = ? ORDER BY position";
            PreparedStatement stCards = conn.prepareStatement( queryCards);
            stCards.setInt(1, setId);
            ResultSet rsCards = stCards.executeQuery();

            //Write cards to array
            Card[] cardArray = new Card[size];
            int arrayIndex = 0;
            while (rsCards.next()){
                cardArray[arrayIndex] = new Card(arrayIndex, rsCards.getString("question"), rsCards.getString("answer"));
                arrayIndex++;
            }

            //CardSet mit getname und dem Card Array erstellen







        }

    }


}
