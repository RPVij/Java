public class Main {
    public static void main(String[] args) {

        boolean gameOver = true;
        int score = 800;
        int levelCompleted = 5;
        int bonus = 100;

        if (score > 1000 && score < 5000){
            System.out.println("Your score was greater than 1000 but less than 5000!");
        } else if (score <= 1000) {
            System.out.println("Your score was less than or equal to 1000!");
        } else {
            System.out.println("Your score was greater than or equal to 5000 !");
        }
    }
}
