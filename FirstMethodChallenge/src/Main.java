public class Main {
    public static void main(String[] args) {
        displayHighScorePosition("Preetish", calculateHighScorePosition(1500));

        displayHighScorePosition("Preetish", calculateHighScorePosition(1000));

        displayHighScorePosition("Preetish", calculateHighScorePosition(500));

        displayHighScorePosition("Preetish", calculateHighScorePosition(100));

        displayHighScorePosition("Preetish", calculateHighScorePosition(25));

    }

    public static void displayHighScorePosition(String playerName, int playerPosition){
        System.out.println(playerName + " managed to get into position " + playerPosition + " on the high score list");
    }

    public static int calculateHighScorePosition(int playerScore){
        if(playerScore >= 1000) return 1;
        else if(playerScore >= 500) return 2;
        else if (playerScore >= 100) return 3;
        else return 4;
    }
}
