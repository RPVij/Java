public class Main {
    public static void main(String[] args) {
//        Player player = new Player();
//        player.name = "Tim";
//        player.health = 20;
//        player.weapon = "Sword";
//
//        int damage = 10;
//        player.looseHealth(damage);
//        System.out.println("Player health: " + player.health);
//        player.health = 100;
//        player.looseHealth(11);
//        System.out.println("Player health: " + player.health);

        EnhancedPlayer tim = new EnhancedPlayer("Tim", 200, "Sword");
        System.out.println(tim.healthRemaining());
    }
}
