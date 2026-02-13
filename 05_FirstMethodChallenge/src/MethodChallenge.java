public class MethodChallenge {
    public static void main(String[] args) {

        int highScorePosition = calculateHighScorePosition(1900);
            displayHighScorePosition("Norin", highScorePosition);

        highScorePosition = calculateHighScorePosition(900);
        displayHighScorePosition("Igris", highScorePosition);

        highScorePosition = calculateHighScorePosition(400);
        displayHighScorePosition("Win", highScorePosition);

        highScorePosition = calculateHighScorePosition(90);
        displayHighScorePosition("Rane", highScorePosition);
    }

    public static void displayHighScorePosition(String playerName, int highScorePosition) {
        System.out.println(playerName + " managed to get into position "
                + highScorePosition + " on the high score list");
    }

    public static int calculateHighScorePosition(int playerScore) {

//        if (playerScore >= 1000) {
//            return 1;
//        } else if (playerScore >= 500 && playerScore < 1000) {
//            return 2;
//        } else if (playerScore >= 100 && playerScore < 500) {
//            return 3;
//        } else {
//            return 4;
//        }

        // this is the other way of method
        
        int position = 5;
        if (playerScore >= 1000) {
            position =1;
        } else if (playerScore >= 500 && playerScore < 1000) {
            position = 2;
        } else if (playerScore >= 100 && playerScore < 500) {
            position = 3;
        }

        return position;
    }
}


























