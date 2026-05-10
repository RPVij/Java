public class Main {
    public static void main(String[] args){
        int switchValue = 2;
        switch (switchValue) {
            case 1:
                System.out.println("Value was 1");
                break;
            case 2:
                System.out.println("Value was 2");
                break;
                case 3: case 4: case 5: case 6: case 7: case 8: case 9:
                    System.out.println("Was a 3, a 4, a 5, a 6, a 7, a 8, or a a 9");
                    System.out.println("Actually it was a " + switchValue);
                    break;
            default:
                System.out.println("Was not 1, 2, 3, 4, 5, 6, 7, 8, or 9");
                break;
        }
    }
}
