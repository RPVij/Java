public class Main {
    public static void main(String[] args) {
        int newScore = calculateScore("Tim", 500);
        System.out.println(newScore);
        int unnamedPlayerScore = calculateScore(75);
        System.out.println(unnamedPlayerScore);
        calculateScore();
    }

    public static int calculateScore(String playerName, int score){
        System.out.println("Player " + playerName + " score: " + score + " points");
        return score *1000;
    }

    public static int calculateScore(int score){
        return calculateScore("Unknown Player", score);
    }

    public static void calculateScore(){
        System.out.println("No player name, no player score");
    }
}
